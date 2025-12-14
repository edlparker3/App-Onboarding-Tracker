package com.example.onboarding.ui;

import com.example.onboarding.model.ApplicationInfo;
import com.example.onboarding.model.ApplicationOnboardingRecord;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.util.Callback;

public class AppOnboardingDialog extends Dialog<ApplicationOnboardingRecord> {

    private final ApplicationOnboardingRecord onboardingRecord;

    public AppOnboardingDialog(ApplicationOnboardingRecord existing,
                               List<ApplicationInfo> applications,
                               List<String> overallStatus,
                               List<String> naReason,
                               List<String> currentPhase) {
        this.onboardingRecord = existing != null ? existing : new ApplicationOnboardingRecord();

        setTitle(existing == null ? "Add Application Onboarding" : "Edit Application Onboarding");
        setHeaderText(existing == null ? "Create a new application onboarding" : "Update application onboarding details");
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        ComboBox<ApplicationInfo> applicationField = new ComboBox<>(FXCollections.observableArrayList(applications));
        applicationField.setPromptText("Select application");
        Callback<javafx.scene.control.ListView<ApplicationInfo>, ListCell<ApplicationInfo>> cellFactory =
                listView -> new ListCell<>() {
                    @Override
                    protected void updateItem(ApplicationInfo item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(item.getAppName() + " (" + item.getITAPID() + ")");
                        }
                    }
                };

        applicationField.setCellFactory(cellFactory);
        applicationField.setButtonCell(cellFactory.call(null));

        if (onboardingRecord.getAppId() != null) {
            applications.stream()
                    .filter(app -> onboardingRecord.getAppId().equals(app.getId()))
                    .findFirst()
                    .ifPresent(applicationField::setValue);
        }

        ComboBox<String> overallStatusField = new ComboBox<>(FXCollections.observableArrayList(overallStatus));
        overallStatusField.setEditable(true);
        if (onboardingRecord.getOverallStatus() != null) {
            if (!overallStatus.contains(onboardingRecord.getOverallStatus())) {
                overallStatusField.getItems().add(onboardingRecord.getOverallStatus());
            }
            overallStatusField.setValue(onboardingRecord.getOverallStatus());
        }

        ComboBox<String> naReasonField = new ComboBox<>(FXCollections.observableArrayList(naReason));
        naReasonField.setEditable(true);
        if (onboardingRecord.getNaReason() != null) {
            if (!naReason.contains(onboardingRecord.getNaReason())) {
                naReasonField.getItems().add(onboardingRecord.getNaReason());
            }
            naReasonField.setValue(onboardingRecord.getNaReason());
        }

        ComboBox<String> currentPhaseield = new ComboBox<>(FXCollections.observableArrayList(currentPhase));
        currentPhaseield.setEditable(true);
        if (onboardingRecord.getCurrentPhase() != null) {
            if (!currentPhase.contains(onboardingRecord.getCurrentPhase())) {
                currentPhaseield.getItems().add(onboardingRecord.getCurrentPhase());
            }
            currentPhaseield.setValue(onboardingRecord.getCurrentPhase());
        }

        TextField targetMonthField = new TextField(onboardingRecord.getTargetMonth());
        TextField platformField = new TextField(onboardingRecord.getPlatform());
        TextField deloitteLeadField = new TextField(onboardingRecord.getDeloitteLead());
        TextField attLeadField = new TextField(onboardingRecord.getAttLead());
        TextField sitLeadField = new TextField(onboardingRecord.getSitLead());
        TextField developerField = new TextField(onboardingRecord.getDeveloper());
        TextField connectorField = new TextField(onboardingRecord.getConnector());
        TextField spRequirementsField = new TextField(onboardingRecord.getSpRequirements());
        TextField entraAuthZField = new TextField(onboardingRecord.getEntraAuthZ());
        TextField workbookComplianceField = new TextField(onboardingRecord.getWorkbookCompliance());
        TextField designField = new TextField(onboardingRecord.getDesign());
        TextField developmentField = new TextField(onboardingRecord.getDevelopent());
        TextField sitField = new TextField(onboardingRecord.getSit());
        TextField stageDeployRequestField = new TextField(onboardingRecord.getStageDeployReq());
        TextField stageMergeField = new TextField(onboardingRecord.getStageMerge());
        TextField stageDeployField = new TextField(onboardingRecord.getStageDeploy());
        TextField uatField = new TextField(onboardingRecord.getUat());
        TextField prodMergeField = new TextField(onboardingRecord.getProdMerge());
        TextField prodDeployField = new TextField(onboardingRecord.getProdDeploy());
        TextField prodGoLiveField = new TextField(onboardingRecord.getProdGoLive());
        TextField pvtField = new TextField(onboardingRecord.getPvt());

        TextArea commentsField = new TextArea(onboardingRecord.getComments());
        commentsField.setPrefRowCount(3);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 15, 10, 15));

        int row = 0;
        grid.addRow(row++, new Label("Application"), applicationField);
        grid.addRow(row++, new Label("Target Month"), targetMonthField);
        grid.addRow(row++, new Label("Platform"), platformField);
        grid.addRow(row++, new Label("Overall Status"), overallStatusField);
        grid.addRow(row++, new Label("Deloitte Lead"), deloitteLeadField);
        grid.addRow(row++, new Label("N/A Reason"), naReasonField);
        grid.addRow(row++, new Label("Current Phase"), currentPhaseield);
        grid.addRow(row++, new Label("SP Requirements"), spRequirementsField);
        grid.addRow(row++, new Label("Entra AuthZ"), entraAuthZField);
        grid.addRow(row++, new Label("Workbook Compliance"), workbookComplianceField);
        grid.addRow(row++, new Label("Design"), designField);
        grid.addRow(row++, new Label("Development"), developmentField);
        grid.addRow(row++, new Label("SIT"), sitField);
        grid.addRow(row++, new Label("Stage Deploy Req"), stageDeployRequestField);
        grid.addRow(row++, new Label("Stage Merge"), stageMergeField);
        grid.addRow(row++, new Label("Stage Deploy"), stageDeployField);
        grid.addRow(row++, new Label("UAT"), uatField);
        grid.addRow(row++, new Label("Prod Merge"), prodMergeField);
        grid.addRow(row++, new Label("Prod Deploy"), prodDeployField);
        grid.addRow(row++, new Label("Prod Go Live"), prodGoLiveField);
        grid.addRow(row++, new Label("PVT"), pvtField);
        grid.addRow(row++, new Label("ATT Lead"), attLeadField);
        grid.addRow(row, new Label("Comments"), commentsField);

        getDialogPane().setContent(grid);

        Button okButton = (Button) getDialogPane().lookupButton(ButtonType.OK);
        okButton.disableProperty().bind(applicationField.valueProperty().isNull());

        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                ApplicationInfo selectedApp = applicationField.getValue();
                if (selectedApp == null) {
                    return null;
                }
                
                String status = overallStatusField.getEditor().getText();
                String phase = currentPhaseield.getEditor().getText();
                String reason = naReasonField.getEditor().getText();

                if (status == null || status.trim().isEmpty()
                        || phase == null || phase.trim().isEmpty()) {
                    return null;
                }

                onboardingRecord.setAppId(selectedApp.getId());
                onboardingRecord.setTargetMonth(targetMonthField.getText().trim());
                onboardingRecord.setPlatform(trim(platformField));
                onboardingRecord.setOverallStatus(status.trim());
                onboardingRecord.setDeloitteLead(trim(deloitteLeadField));
                onboardingRecord.setAttLead(trim(attLeadField));
                onboardingRecord.setSitLead(trim(sitLeadField));
                onboardingRecord.setDeveloper(trim(developerField));
                onboardingRecord.setConnetor(trim(connectorField));
                onboardingRecord.setCurrentPhase(phase.trim());
                onboardingRecord.setSpRequirements(trim(spRequirementsField));
                onboardingRecord.setEntraAuthZ(trim(entraAuthZField));
                onboardingRecord.setWorkbookCompliance(trim(workbookComplianceField));
                onboardingRecord.setDesign(trim(designField));
                onboardingRecord.setDevelopment(trim(developmentField));
                onboardingRecord.setSit(trim(sitField));
                onboardingRecord.setStageDepoloyReq(trim(stageDeployRequestField));
                onboardingRecord.setStageMerge(trim(stageMergeField));
                onboardingRecord.setStageDeploy(trim(stageDeployField));
                onboardingRecord.setUat(trim(uatField));
                onboardingRecord.setProdMerge(trim(prodMergeField));
                onboardingRecord.setProdDeploy(trim(prodDeployField));
                onboardingRecord.setProdGoLive(trim(prodGoLiveField));
                onboardingRecord.setPvt(trim(pvtField));
                onboardingRecord.setNaReason(reason.trim());
                onboardingRecord.setComments(trim(commentsField));
                return onboardingRecord;
            }
            return null;
        });
    }

    private String trim(TextArea field) {
        return field.getText() == null ? null : field.getText().trim();
    }

    private String trim(TextField field) {
        return field.getText() == null ? null : field.getText().trim();
    }
}
