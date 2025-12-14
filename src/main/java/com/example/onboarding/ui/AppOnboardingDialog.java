package com.example.onboarding.ui;

import com.example.onboarding.model.ApplicationInfo;
import com.example.onboarding.model.ApplicationOnboardingRecord;

import java.util.List;
import java.util.function.Predicate;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class AppOnboardingDialog extends Dialog<ApplicationOnboardingRecord> {

    private final ApplicationOnboardingRecord onboardingRecord;

    public AppOnboardingDialog(ApplicationOnboardingRecord existing, List<String> overallStatus, List<String> naReason, List<String> currentPhase) {
        this.onboardingRecord = existing != null ? existing : new ApplicationOnboardingRecord();

        setTitle(existing == null ? "Add Application Onboarding" : "Edit Application Onboarding");
        setHeaderText(existing == null ? "Create a new application onboarding" : "Update application onboarding details");
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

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
        targetMonthField.setPrefWidth(50);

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

        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                String status = overallStatusField.getEditor().getText();
                String phase = currentPhaseield.getEditor().getText();
                String reason = naReasonField.getEditor().getText();

                if (status == null || status.trim().isEmpty()
                        || phase == null || phase.trim().isEmpty()) {
                    return null;
                }

                onboardingRecord.setTargetMonth(targetMonthField.getText().trim());
                onboardingRecord.setPlatform(platformField.getText().trim());
                onboardingRecord.setOverallStatus(status.trim());
                onboardingRecord.setDeloitteLead(deloitteLeadField.getText().trim());
                onboardingRecord.setAttLead(attLeadField.getText().trim());
                onboardingRecord.setSitLead(sitLeadField.getText().trim());
                onboardingRecord.setDeveloper(developerField.getText().trim());
                onboardingRecord.setConnetor(connectorField.getText().trim());
                onboardingRecord.setCurrentPhase(phase.trim());
                onboardingRecord.setSpRequirements(spRequirementsField.getText().trim());
                onboardingRecord.setEntraAuthZ(entraAuthZField.getText().trim());
                onboardingRecord.setWorkbookCompliance(workbookComplianceField.getText().trim());
                onboardingRecord.setDesign(designField.getText().trim());
                onboardingRecord.setDevelopment(developmentField.getText().trim());
                onboardingRecord.setSit(sitField.getText().trim());
                onboardingRecord.setStageDepoloyReq(stageDeployRequestField.getText().trim());
                onboardingRecord.setStageMerge(stageMergeField.getText().trim());
                onboardingRecord.setStageDeploy(stageDeployField.getText().trim());
                onboardingRecord.setUat(uatField.getText().trim());
                onboardingRecord.setProdMerge(prodMergeField.getText().trim());
                onboardingRecord.setProdDeploy(prodDeployField.getText().trim());
                onboardingRecord.setProdGoLive(prodGoLiveField.getText().trim());
                onboardingRecord.setPvt(pvtField.getText().trim());
                onboardingRecord.setNaReason(reason.trim());
                onboardingRecord.setComments(trim(commentsField));
                return onboardingRecord;
            }
            return null;
        });
    }

    private boolean isBlank(TextField field) {
        return field.getText() == null || field.getText().trim().isEmpty();
    }

    private boolean isBlank(TextArea field) {
        return field.getText() == null || field.getText().trim().isEmpty();
    }

    private String trim(TextField field) {
        return field.getText() == null ? null : field.getText().trim();
    }

    private String trim(TextArea field) {
        return field.getText() == null ? null : field.getText().trim();
    }
}
