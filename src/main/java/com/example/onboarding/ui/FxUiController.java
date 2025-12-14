package com.example.onboarding.ui;

import com.example.onboarding.model.AccessLevel;
import com.example.onboarding.model.ApplicationInfo;
import com.example.onboarding.model.ApplicationOnboardingRecord;
import com.example.onboarding.model.RaidLogEntry;
import com.example.onboarding.model.UserAccount;
import com.example.onboarding.service.ApplicationInfoService;
import com.example.onboarding.service.ApplicationOnboardingService;
import com.example.onboarding.service.DropdownService;
import com.example.onboarding.service.RaidLogService;
import com.example.onboarding.service.UserService;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.springframework.stereotype.Component;

@Component
public class FxUiController {

    private final UserService userService;
    private final ApplicationInfoService applicationInfoService;
    private final RaidLogService raidLogService;
    private final DropdownService dropdownService;
    private final ApplicationOnboardingService applicationOnboardingService;

    private Stage primaryStage;
    private UserAccount currentUser;
    private TableView<ApplicationInfo> applicationTable;
    private TableView<UserAccount> userTable;
    private TableView<RaidLogEntry> raidTable;
    private TableView<ApplicationOnboardingRecord> appOnboardingTable;
    private final ObservableList<RaidLogEntry> raidEntries = FXCollections.observableArrayList();
    private final FilteredList<RaidLogEntry> raidFiltered = new FilteredList<>(raidEntries, entry -> true);
    private final Map<Long, String> applicationNameLookup = new HashMap<>();
    private ComboBox<String> categoryFilter;
    private ComboBox<String> priorityFilter;
    private TextField raidSearchField;

    public FxUiController(UserService userService,
                          ApplicationInfoService applicationInfoService,
                          RaidLogService raidLogService,
                          DropdownService dropdownService,
                          ApplicationOnboardingService applicationOnboardingService) {
        this.userService = userService;
        this.applicationInfoService = applicationInfoService;
        this.raidLogService = raidLogService;
        this.dropdownService = dropdownService;
        this.applicationOnboardingService = applicationOnboardingService;
    }

    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("App Onboarding Tracker");
        showLoginScene();
        primaryStage.show();
    }

    private void showLoginScene() {
        VBox container = new VBox(12);
        container.setPadding(new Insets(40));
        Label title = new Label("Sign in to continue");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Label status = new Label();
        status.setStyle("-fx-text-fill: #b91c1c;");

        Button loginButton = new Button("Login");
        loginButton.setDefaultButton(true);
        loginButton.setOnAction(event -> {
            if (usernameField.getText().isBlank() || passwordField.getText().isBlank()) {
                status.setText("Enter username and password");
                return;
            }
            Optional<UserAccount> user = userService.authenticate(
                    usernameField.getText().trim(),
                    passwordField.getText()
            );
            if (user.isPresent()) {
                currentUser = user.get();
                showMainScene();
            } else {
                status.setText("Invalid credentials. Try again.");
            }
        });

        container.getChildren().addAll(title, usernameField, passwordField, loginButton, status);
        Scene scene = new Scene(container, 400, 250);
        primaryStage.setScene(scene);
    }

    private void showMainScene() {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(12));

        Label welcome = new Label("Signed in as " + currentUser.getFirstName() + " " + currentUser.getLastName());

        Button logout = new Button("Logout");
        logout.setOnAction(e -> {
            currentUser = null;
            showLoginScene();
        });

        HBox header = new HBox(10, welcome, logout);
        header.setAlignment(Pos.CENTER_LEFT);
        layout.setTop(header);

        TabPane tabs = new TabPane();
        switch(currentUser.getAccessLevel()){
            case ADMIN -> {
                tabs.getTabs().add(buildApplicationsTab());
                tabs.getTabs().add(buildRaidTab());
                tabs.getTabs().add(buildUsersTab());
                tabs.getTabs().add(buildAppOnboardingTab());
            }
            case READ_ONLY -> {
                tabs.getTabs().add(buildRaidTab());
                tabs.getTabs().add(buildAppOnboardingTab());
            }
            case READ_WRITE-> {
                tabs.getTabs().add(buildRaidTab());
                tabs.getTabs().add(buildAppOnboardingTab());
            }
        }

        layout.setCenter(tabs);

        Scene scene = new Scene(layout, 1100, 650);
        primaryStage.setScene(scene);
    }

    private Tab buildApplicationsTab() {
        applicationTable = new TableView<>();
        applicationTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_NEXT_COLUMN);

        TableColumn<ApplicationInfo, String> itapCol = new TableColumn<>("ITAP ID");
        itapCol.setCellValueFactory(new PropertyValueFactory<>("itapid"));

        TableColumn<ApplicationInfo, String> appnameCol = new TableColumn<>("Application Name");
        appnameCol.setCellValueFactory(new PropertyValueFactory<>("appName"));

        TableColumn<ApplicationInfo, String> soxCol = new TableColumn<>("SOX Status");
        soxCol.setCellValueFactory(new PropertyValueFactory<>("sox"));

        TableColumn<ApplicationInfo, String> appAVPCol = new TableColumn<>("Applicaiton AVP");
        appAVPCol.setCellValueFactory(new PropertyValueFactory<>("appAVP"));

        TableColumn<ApplicationInfo, String> appOwnerCol = new TableColumn<>("Application Owner");
        appOwnerCol.setCellValueFactory(new PropertyValueFactory<>("appOwner"));

        TableColumn<ApplicationInfo, String> dbPOCCol = new TableColumn<>("DB POC");
        dbPOCCol.setCellValueFactory(new PropertyValueFactory<>("dbPOC"));

        TableColumn<ApplicationInfo, String> osPOCCol = new TableColumn<>("OS POC");
        osPOCCol.setCellValueFactory(new PropertyValueFactory<>("osPOC"));

        applicationTable.getColumns().addAll(java.util.List.of(itapCol, appnameCol, soxCol, appAVPCol, appOwnerCol, dbPOCCol, osPOCCol));
        refreshApplications();

        Button add = new Button("Add");
        add.setOnAction(e -> openApplicationDialog(null));

        Button edit = new Button("Edit");
        edit.setOnAction(e -> {
            ApplicationInfo selected = applicationTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showWarning("Select an application to edit.");
                return;
            }
            openApplicationDialog(selected);
        });

        Button delete = new Button("Delete");
        delete.setOnAction(e -> deleteApplication());

        if (isReadOnly()) {
            add.setDisable(true);
            edit.setDisable(true);
            delete.setDisable(true);
        }

        Button refresh = new Button("Refresh");
        refresh.setOnAction(e -> refreshApplications());

        HBox actions = new HBox(10, add, edit, delete, refresh);
        actions.setAlignment(Pos.CENTER_LEFT);
        actions.setPadding(new Insets(10, 0, 10, 0));

        VBox content = new VBox(actions, applicationTable);
        VBox.setVgrow(applicationTable, Priority.ALWAYS);

        Tab tab = new Tab("Applications", content);
        tab.setClosable(false);
        return tab;
    }

    private Tab buildAppOnboardingTab(){
        appOnboardingTable = new TableView<>();
        appOnboardingTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_NEXT_COLUMN);

        TableColumn<ApplicationOnboardingRecord, String> appNameCol = new TableColumn<>("Application");
        appNameCol.setCellValueFactory(cellData -> {
            Long appId = cellData.getValue().getAppId();
            return new SimpleStringProperty(resolveApplicationName(appId));
        });

        TableColumn<ApplicationOnboardingRecord, Long> targetMonthCol = new TableColumn<>("Target Month");
        targetMonthCol.setCellValueFactory(new PropertyValueFactory<>("targetMonth"));

        TableColumn<ApplicationOnboardingRecord, String> overallStatusCol = new TableColumn<>("Overall Status");
        overallStatusCol.setCellValueFactory(new PropertyValueFactory<>("overallStatus"));
        overallStatusCol.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                    return;
                }

                setText(item);
                
                switch(item) {
                    case "Off Track" -> setStyle("-fx-background-color: #FA3007;");
                    case "At Risk" -> setStyle("-fx-background-color: #FF7F50;");
                    case "Complete" -> setStyle("-fx-background-color: #0727FA;");
                    case "In Progress" -> setStyle("-fx-background-color: #7CFC00;");
                    default -> setStyle("");
                }
            }
        });

        TableColumn<ApplicationOnboardingRecord, Long> deloitteLeadCol = new TableColumn<>("Deloitte Lead");
        deloitteLeadCol.setCellValueFactory(new PropertyValueFactory<>("deloitteLead"));

        TableColumn<ApplicationOnboardingRecord, Long> attLeadCol = new TableColumn<>("ATT Lead");
        attLeadCol.setCellValueFactory(new PropertyValueFactory<>("attLead"));

        TableColumn<ApplicationOnboardingRecord, Long> connectorCol = new TableColumn<>("Connector");
        connectorCol.setCellValueFactory(new PropertyValueFactory<>("connector"));

        TableColumn<ApplicationOnboardingRecord, Long> commentsCol = new TableColumn<>("Comments");
        commentsCol.setCellValueFactory(new PropertyValueFactory<>("comments"));

        appOnboardingTable.getColumns().addAll(java.util.List.of(appNameCol, targetMonthCol, overallStatusCol, deloitteLeadCol, attLeadCol, connectorCol, commentsCol));
        refreshAppOnboardingRecords();

        Button refresh = new Button("Refresh");
        refresh.setOnAction(e -> refreshAppOnboardingRecords());

        Button add = new Button("Add");
        add.setOnAction(e -> openApplicationOnboardingDialog(null));

        Button edit = new Button("Edit");
        edit.setOnAction(e -> {
            ApplicationOnboardingRecord selected = appOnboardingTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showWarning("Select an onboarding record to edit.");
                return;
            }
            openApplicationOnboardingDialog(selected);
        });

        if (isReadOnly()) {
            add.setDisable(true);
            edit.setDisable(true);
        }

        HBox actions = new HBox(10, refresh, add, edit);
        actions.setAlignment(Pos.CENTER_LEFT);
        actions.setPadding(new Insets(10, 0, 10, 0));

        VBox content = new VBox(actions, appOnboardingTable);
        VBox.setVgrow(appOnboardingTable, Priority.ALWAYS);

        Tab tab = new Tab("Application Onboarding", content);
        tab.setClosable(false);
        return tab;
    }

    private Tab buildRaidTab() {
        raidTable = new TableView<>();
        raidTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        raidTable.setItems(raidFiltered);

        TableColumn<RaidLogEntry, String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        TableColumn<RaidLogEntry, String> priorityCol = new TableColumn<>("Priority");
        priorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));
        priorityCol.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                    return;
                }
                setText(item);

                switch(item) {
                    case "Critical" -> setStyle("-fx-background-color: #FA3007;");
                    case "High" -> setStyle("-fx-background-color: #FF7F50;");
                    case "Medium" -> setStyle("-fx-background-color: #FFD700;");
                    case "Low" -> setStyle("-fx-background-color: #7CFC00;");
                    default -> setStyle("");
                }
            }
        });

        TableColumn<RaidLogEntry, String> areaCol = new TableColumn<>("Area");
        areaCol.setCellValueFactory(new PropertyValueFactory<>("area"));

        TableColumn<RaidLogEntry, String> appCol = new TableColumn<>("Application");
        appCol.setCellValueFactory(new PropertyValueFactory<>("applicationName"));

        TableColumn<RaidLogEntry, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<RaidLogEntry, String> dueCol = new TableColumn<>("Due");
        dueCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));

        raidTable.getColumns().addAll(java.util.List.of(categoryCol, priorityCol, areaCol, appCol, statusCol, dueCol));

        categoryFilter = new ComboBox<>();
        categoryFilter.setPromptText("All categories");
        categoryFilter.getItems().setAll(dropdownService.findValues("category"));
        categoryFilter.valueProperty().addListener((obs, oldValue, newValue) -> applyRaidFilters());

        priorityFilter = new ComboBox<>();
        priorityFilter.setPromptText("All priorities");
        priorityFilter.getItems().setAll(dropdownService.findValues("priority"));
        priorityFilter.valueProperty().addListener((obs, oldValue, newValue) -> applyRaidFilters());

        raidSearchField = new TextField();
        raidSearchField.setPromptText("Search area, application, status, owner…");
        raidSearchField.textProperty().addListener((obs, oldValue, newValue) -> applyRaidFilters());

        Button clearFilters = new Button("Clear Filters");
        clearFilters.setOnAction(e -> {
            categoryFilter.getSelectionModel().clearSelection();
            priorityFilter.getSelectionModel().clearSelection();
            raidSearchField.clear();
            applyRaidFilters();
        });

        HBox filterBar = new HBox(10,
                new Label("Category"), categoryFilter,
                new Label("Priority"), priorityFilter,
                new Label("Search"), raidSearchField,
                clearFilters);
        filterBar.setAlignment(Pos.CENTER_LEFT);
        filterBar.setPadding(new Insets(0, 0, 10, 0));
        HBox.setHgrow(raidSearchField, Priority.ALWAYS);

        refreshRaidLog();

        Button add = new Button("Add");
        add.setOnAction(e -> openRaidDialog(null));

        Button edit = new Button("Edit");
        edit.setOnAction(e -> {
            RaidLogEntry selected = raidTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showWarning("Select an entry to edit.");
                return;
            }
            openRaidDialog(selected);
        });

        Button delete = new Button("Delete");
        delete.setOnAction(e -> deleteRaidEntry());

        if (isReadOnly()) {
            add.setDisable(true);
            edit.setDisable(true);
            delete.setDisable(true);
        }

        Button refresh = new Button("Refresh");
        refresh.setOnAction(e -> refreshRaidLog());

        HBox actions = new HBox(10, add, edit, delete, refresh);
        actions.setAlignment(Pos.CENTER_LEFT);
        actions.setPadding(new Insets(10, 0, 10, 0));

        VBox content = new VBox(filterBar, actions, raidTable);
        VBox.setVgrow(raidTable, Priority.ALWAYS);

        Tab tab = new Tab("RAID Log", content);
        tab.setClosable(false);
        return tab;
    }

    private Tab buildUsersTab() {
        userTable = new TableView<>();
        userTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        TableColumn<UserAccount, String> usernameCol = new TableColumn<>("Username");
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        TableColumn<UserAccount, AccessLevel> accessCol = new TableColumn<>("Access Level");
        accessCol.setCellValueFactory(new PropertyValueFactory<>("accessLevel"));

        TableColumn<UserAccount, AccessLevel> firstnameCol = new TableColumn<>("First Name");
        firstnameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<UserAccount, AccessLevel> lastnameCol = new TableColumn<>("Last Name");
        lastnameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        userTable.getColumns().addAll(java.util.List.of(usernameCol, accessCol, firstnameCol, lastnameCol));
        refreshUsers();

        Button addUser = new Button("Add User");
        addUser.setOnAction(e -> openUserDialog());

        Button resetPassword = new Button("Reset Password");
        resetPassword.setOnAction(e -> resetSelectedPassword());

        Button changeRole = new Button("Change Access");
        changeRole.setOnAction(e -> changeUserAccess());

        HBox actions = new HBox(10, addUser, resetPassword, changeRole);
        actions.setAlignment(Pos.CENTER_LEFT);
        actions.setPadding(new Insets(10, 0, 10, 0));

        VBox content = new VBox(actions, userTable);
        VBox.setVgrow(userTable, Priority.ALWAYS);

        Tab tab = new Tab("Users", content);
        tab.setClosable(false);
        return tab;
    }

    private void openUserDialog() {
        UserEditorDialog dialog = new UserEditorDialog();
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(result -> {
            if (userService.usernameExists(result.username())) {
                showWarning("Username already in use.");
                return;
            }
            userService.createUser(result.username(), result.password(), result.accessLevel(), result.firstName(), result.lastName());
            refreshUsers();
        });
    }

    private void resetSelectedPassword() {
        UserAccount user = userTable.getSelectionModel().getSelectedItem();
        if (user == null) {
            showWarning("Select a user first.");
            return;
        }
        javafx.scene.control.TextInputDialog dialog = new javafx.scene.control.TextInputDialog();
        dialog.setTitle("Reset Password");
        dialog.setHeaderText("Enter a new password for " + user.getUsername());
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(password -> {
            if (password.isBlank()) {
                showWarning("Password cannot be empty.");
                return;
            }
            userService.resetPassword(user.getId(), password);
            showInfo("Password reset", "Password updated for " + user.getUsername());
        });
    }

    private void changeUserAccess() {
        UserAccount user = userTable.getSelectionModel().getSelectedItem();
        if (user == null) {
            showWarning("Select a user first.");
            return;
        }
        ChoiceDialog<AccessLevel> dialog = new ChoiceDialog<>(user.getAccessLevel(), AccessLevel.values());
        dialog.setTitle("Change Access");
        dialog.setHeaderText("Select a new access level for " + user.getUsername());
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(access -> {
            userService.updateAccessLevel(user.getId(), access);
            refreshUsers();
        });
    }

    private void openRaidDialog(RaidLogEntry existing) {
        RaidLogDialog dialog = new RaidLogDialog(existing,
                dropdownService.findValues("category"),
                dropdownService.findValues("priority"),
            dropdownService.findValues("area"));
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(raidLogService::save);
        refreshRaidLog();
    }

    private void openApplicationOnboardingDialog(ApplicationOnboardingRecord existing) {
        AppOnboardingDialog dialog = new AppOnboardingDialog(existing,
                applicationInfoService.findAll(),
                dropdownService.findValues("app_status"),
                dropdownService.findValues("deferred_reason"),
                dropdownService.findValues("onboarding_phase"
                ));
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(applicationOnboardingService::save);

        refreshAppOnboardingRecords();
    }

    private void openApplicationDialog(ApplicationInfo existing) {
        ApplicationDialog dialog = new ApplicationDialog(existing,
                itapid -> applicationInfoService.itapExists(itapid).isPresent());
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(application -> {
            applicationInfoService.save(application);
            refreshApplications();
        });
    }

    private void deleteApplication() {
        ApplicationInfo app = applicationTable.getSelectionModel().getSelectedItem();
        if (app == null) {
            showWarning("Select an application to delete.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete application " + app.getAppName() + "?",
                ButtonType.OK, ButtonType.CANCEL);
        alert.initOwner(primaryStage);
        alert.showAndWait().ifPresent(button -> {
            if (button == ButtonType.OK) {
                applicationInfoService.delete(app.getId());
                refreshApplications();
            }
        });
    }

    private void deleteRaidEntry() {
        RaidLogEntry entry = raidTable.getSelectionModel().getSelectedItem();
        if (entry == null) {
            showWarning("Select an entry to delete.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete entry \"" + entry.getCategory() + "\"?",
                ButtonType.OK, ButtonType.CANCEL);
        alert.initOwner(primaryStage);
        alert.showAndWait().ifPresent(button -> {
            if (button == ButtonType.OK) {
                raidLogService.delete(entry.getId());
                refreshRaidLog();
            }
        });
    }

    private void refreshUsers() {
        if (userTable != null) {
            userTable.setItems(FXCollections.observableArrayList(userService.findAll()));
        }
    }

    private void refreshApplications() {
        if (applicationTable != null) {
            applicationTable.setItems(FXCollections.observableArrayList(applicationInfoService.findAll()));
        }
    }

    private void refreshAppOnboardingRecords(){
        if(appOnboardingTable != null){
            applicationNameLookup.clear();
            applicationInfoService.findAll()
                    .forEach(info -> applicationNameLookup.put(info.getId(), info.getAppName()));
            appOnboardingTable.setItems(FXCollections.observableArrayList(applicationOnboardingService.findAll()));
        }
    }

    private void refreshRaidLog() {
        raidEntries.setAll(raidLogService.findAll());
        if (categoryFilter != null) {
            categoryFilter.getItems().setAll(dropdownService.findValues("category"));
        }
        if (priorityFilter != null) {
            priorityFilter.getItems().setAll(dropdownService.findValues("priority"));
        }
        applyRaidFilters();
    }

    private void applyRaidFilters() {
        String category = categoryFilter != null ? categoryFilter.getValue() : null;
        String priority = priorityFilter != null ? priorityFilter.getValue() : null;
        String keyword = raidSearchField != null ? raidSearchField.getText() : null;
        raidFiltered.setPredicate(entry -> {
            if (entry == null) {
                return false;
            }
            if (category != null && !category.isBlank()) {
                if (entry.getCategory() == null || !entry.getCategory().equalsIgnoreCase(category)) {
                    return false;
                }
            }
            if (priority != null && !priority.isBlank()) {
                if (entry.getPriority() == null || !entry.getPriority().equalsIgnoreCase(priority)) {
                    return false;
                }
            }
            if (keyword != null && !keyword.isBlank()) {
                String needle = keyword.toLowerCase();
                return containsIgnoreCase(entry.getArea(), needle)
                        || containsIgnoreCase(entry.getApplicationName(), needle)
                        || containsIgnoreCase(entry.getStatus(), needle)
                        || containsIgnoreCase(entry.getOwner(), needle)
                        || containsIgnoreCase(entry.getCategory(), needle)
                        || containsIgnoreCase(entry.getPriority(), needle);
            }
            return true;
        });
    }

    private boolean containsIgnoreCase(String value, String keyword) {
        return value != null && keyword != null && value.toLowerCase().contains(keyword);
    }

    private String resolveApplicationName(Long appId) {
        if (appId == null) {
            return "";
        }
        return applicationNameLookup.getOrDefault(appId, "App #" + appId);
    }

    private boolean isReadOnly() {
        return currentUser == null || currentUser.getAccessLevel() == AccessLevel.READ_ONLY;
    }

    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING, message, ButtonType.OK);
        alert.initOwner(primaryStage);
        alert.showAndWait();
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.setTitle(title);
        alert.initOwner(primaryStage);
        alert.showAndWait();
    }
}
