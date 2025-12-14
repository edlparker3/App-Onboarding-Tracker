package com.example.onboarding.ui;

import com.example.onboarding.model.ApplicationInfo;
import java.util.function.Predicate;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
//import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class ApplicationDialog extends Dialog<ApplicationInfo> {

    private final ApplicationInfo application;

    public ApplicationDialog(ApplicationInfo existing, Predicate<String> codeExists) {
        this.application = existing != null ? existing : new ApplicationInfo();

        setTitle(existing == null ? "Add Application" : "Edit Application");
        setHeaderText(existing == null ? "Create a new application" : "Update application details");
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        TextField itapIDField = new TextField(application.getITAPID());
        TextField appNameField = new TextField(application.getAppName());
        TextField soxField = new TextField(application.getSox());
        TextField appOwnerField = new TextField(application.getAppOwner());
        TextField appAVPField = new TextField(application.getAppAVP());
        TextField appITOwnerField = new TextField(application.getITOwner());
        TextField appTechPOCField = new TextField(application.getAppTechPOC());
        TextField dbPOCField = new TextField(application.getdbPOC());
        TextField dbTypeField = new TextField(application.getdbType());
        TextField osPOCField = new TextField(application.getOSPOC());
        TextField osTypeField = new TextField(application.getOSType());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 15, 10, 15));
        int row = 0;
        grid.addRow(row++, new Label("ITAP ID"), itapIDField);
        grid.addRow(row++, new Label("Application Name"), appNameField);
        grid.addRow(row++, new Label("SOX Status"), soxField);
        grid.addRow(row++, new Label("App AVP"), appAVPField);
        grid.addRow(row++, new Label("App Owner"), appOwnerField);
        grid.addRow(row++, new Label("IT Owner"), appITOwnerField);
        grid.addRow(row++, new Label("Tech POC"), appTechPOCField);
        grid.addRow(row++, new Label("DB POC"), dbPOCField);
        grid.addRow(row++, new Label("DB Type"), dbTypeField);
        grid.addRow(row++, new Label("OS POC"), osPOCField);
        grid.addRow(row++, new Label("OS Type"), osTypeField);

        Label validationLabel = new Label();
        validationLabel.setStyle("-fx-text-fill: #b91c1c;");
        grid.add(validationLabel, 0, row, 2, 1);

        getDialogPane().setContent(grid);

        Button saveButton = (Button) getDialogPane().lookupButton(ButtonType.OK);
        saveButton.addEventFilter(ActionEvent.ACTION, event -> {
            validationLabel.setText("");
            //Long id = application.getId();
            String itapid = trim(itapIDField);
            String appname = trim(appNameField);

            if (itapid == null || itapid.isEmpty()) {
                validationLabel.setText("Application ITAP ID is required.");
                event.consume();
                return;
            }
            if (appname == null || appname.isEmpty()) {
                validationLabel.setText("Application name is required.");
                event.consume();
                return;
            }
            //if (itapExists.test(itapid,id)) {
            //    validationLabel.setText("ITAP ID must be unique.");
            //    event.consume();
            //    return;
            //}

            application.setITAPID(itapid);
            application.setAppName(appname);
            application.setSox(trimOptional(soxField));
            application.setAppAVP(trimOptional(appAVPField));
            application.setAppOwner(trimOptional(appOwnerField));
            application.setITOwner(trimOptional(appITOwnerField));
            application.setTechPOC(trimOptional(appTechPOCField));
            application.setDBPOC(trimOptional(dbPOCField));
            application.setDBType(trimOptional(dbTypeField));
            application.setOSPOC(trimOptional(osPOCField));
            application.setOSType(trimOptional(osTypeField));
            
        });

        setResultConverter(button -> button == ButtonType.OK ? application : null);
    }

    private String trim(TextField field) {
        return field.getText() == null ? null : field.getText().trim();
    }

    private String trimOptional(TextField field) {
        String value = trim(field);
        return value == null || value.isEmpty() ? null : value;
    }

    //private String trimOptional(TextArea field) {
    //    if (field.getText() == null) {
    //        return null;
    //    }
    //    String value = field.getText().trim();
    //    return value.isEmpty() ? null : value;
    //}
}
