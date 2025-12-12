package com.example.onboarding.ui;

import com.example.onboarding.model.AccessLevel;
import com.example.onboarding.model.OnboardingRecord;
import com.example.onboarding.model.UserAccount;
import com.example.onboarding.service.OnboardingRecordService;
import com.example.onboarding.service.UserService;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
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
    private final OnboardingRecordService recordService;

    private Stage primaryStage;
    private UserAccount currentUser;
    private TableView<OnboardingRecord> recordTable;
    private TableView<UserAccount> userTable;

    public FxUiController(UserService userService, OnboardingRecordService recordService) {
        this.userService = userService;
        this.recordService = recordService;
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

        Label welcome = new Label("Signed in as " + currentUser.getUsername()
                + " (" + currentUser.getAccessLevel() + ")");

        Button logout = new Button("Logout");
        logout.setOnAction(e -> {
            currentUser = null;
            showLoginScene();
        });

        HBox header = new HBox(10, welcome, logout);
        header.setAlignment(Pos.CENTER_LEFT);
        layout.setTop(header);

        TabPane tabs = new TabPane();
        tabs.getTabs().add(buildRecordsTab());
        if (currentUser.getAccessLevel() == AccessLevel.READ_WRITE) {
            tabs.getTabs().add(buildUsersTab());
        }
        layout.setCenter(tabs);

        Scene scene = new Scene(layout, 1100, 650);
        primaryStage.setScene(scene);
    }

    private Tab buildRecordsTab() {
        recordTable = new TableView<>();
        recordTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<OnboardingRecord, String> itapCol = new TableColumn<>("iTAP");
        itapCol.setCellValueFactory(new PropertyValueFactory<>("itap"));

        TableColumn<OnboardingRecord, String> appCol = new TableColumn<>("Application");
        appCol.setCellValueFactory(new PropertyValueFactory<>("applicationName"));

        TableColumn<OnboardingRecord, String> releaseCol = new TableColumn<>("Release");
        releaseCol.setCellValueFactory(new PropertyValueFactory<>("releaseMonth"));

        TableColumn<OnboardingRecord, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("onboardingStatus"));

        TableColumn<OnboardingRecord, String> phaseCol = new TableColumn<>("Phase");
        phaseCol.setCellValueFactory(new PropertyValueFactory<>("onboardingPhase"));

        recordTable.getColumns().addAll(itapCol, appCol, releaseCol, statusCol, phaseCol);
        refreshRecords();

        Button add = new Button("Add");
        add.setOnAction(e -> openRecordDialog(null));

        Button edit = new Button("Edit");
        edit.setOnAction(e -> {
            OnboardingRecord selected = recordTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showWarning("Select a record to edit.");
                return;
            }
            openRecordDialog(selected);
        });

        Button delete = new Button("Delete");
        delete.setOnAction(e -> deleteSelectedRecord());

        if (isReadOnly()) {
            add.setDisable(true);
            edit.setDisable(true);
            delete.setDisable(true);
        }

        Button refresh = new Button("Refresh");
        refresh.setOnAction(e -> refreshRecords());

        HBox actions = new HBox(10, add, edit, delete, refresh);
        actions.setAlignment(Pos.CENTER_LEFT);
        actions.setPadding(new Insets(10, 0, 10, 0));

        VBox content = new VBox(actions, recordTable);
        VBox.setVgrow(recordTable, Priority.ALWAYS);

        Tab tab = new Tab("Records", content);
        tab.setClosable(false);
        return tab;
    }

    private Tab buildUsersTab() {
        userTable = new TableView<>();
        userTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<UserAccount, String> usernameCol = new TableColumn<>("Username");
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        TableColumn<UserAccount, AccessLevel> accessCol = new TableColumn<>("Access Level");
        accessCol.setCellValueFactory(new PropertyValueFactory<>("accessLevel"));

        userTable.getColumns().addAll(usernameCol, accessCol);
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

    private void openRecordDialog(OnboardingRecord selected) {
        boolean newRecord = selected == null;
        RecordEditorDialog dialog = new RecordEditorDialog(selected, newRecord);
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(record -> {
            if (newRecord && recordService.findById(record.getItap()).isPresent()) {
                showWarning("A record with that iTAP already exists.");
                return;
            }
            recordService.save(record);
            refreshRecords();
        });
    }

    private void deleteSelectedRecord() {
        OnboardingRecord selected = recordTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Select a record to delete.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete record " + selected.getItap() + "?",
                ButtonType.OK,
                ButtonType.CANCEL);
        alert.initOwner(primaryStage);
        alert.showAndWait().ifPresent(button -> {
            if (button == ButtonType.OK) {
                recordService.delete(selected.getItap());
                refreshRecords();
            }
        });
    }

    private void openUserDialog() {
        UserEditorDialog dialog = new UserEditorDialog();
        dialog.initOwner(primaryStage);
        dialog.showAndWait().ifPresent(result -> {
            if (userService.usernameExists(result.username())) {
                showWarning("Username already in use.");
                return;
            }
            userService.createUser(result.username(), result.password(), result.accessLevel());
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

    private void refreshRecords() {
        recordTable.setItems(FXCollections.observableArrayList(recordService.findAll()));
    }

    private void refreshUsers() {
        if (userTable != null) {
            userTable.setItems(FXCollections.observableArrayList(userService.findAll()));
        }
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
