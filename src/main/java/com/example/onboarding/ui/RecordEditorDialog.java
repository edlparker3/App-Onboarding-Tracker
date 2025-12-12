package com.example.onboarding.ui;

import com.example.onboarding.model.OnboardingRecord;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class RecordEditorDialog extends Dialog<OnboardingRecord> {

    public RecordEditorDialog(OnboardingRecord existing, boolean allowItapEdit) {
        setTitle(existing == null ? "Add Record" : "Edit Record");
        setHeaderText(existing == null ? "Create a new onboarding record" : "Update onboarding record");

        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        TextField itapField = new TextField();
        TextField nameField = new TextField();
        TextField releaseField = new TextField();
        TextField statusField = new TextField();
        TextField phaseField = new TextField();

        itapField.setPromptText("ITAP-123");
        nameField.setPromptText("Application Name");
        releaseField.setPromptText("2024-09");
        statusField.setPromptText("Status");
        phaseField.setPromptText("Phase");

        if (existing != null) {
            itapField.setText(existing.getItap());
            nameField.setText(existing.getApplicationName());
            releaseField.setText(existing.getReleaseMonth());
            statusField.setText(existing.getOnboardingStatus());
            phaseField.setText(existing.getOnboardingPhase());
        }

        if (!allowItapEdit) {
            itapField.setDisable(true);
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 15, 10, 15));

        grid.addRow(0, new Label("iTAP"), itapField);
        grid.addRow(1, new Label("Application"), nameField);
        grid.addRow(2, new Label("Release Month"), releaseField);
        grid.addRow(3, new Label("Status"), statusField);
        grid.addRow(4, new Label("Phase"), phaseField);

        getDialogPane().setContent(grid);

        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                String itap = itapField.getText() == null ? "" : itapField.getText().trim();
                String app = nameField.getText() == null ? "" : nameField.getText().trim();
                String release = releaseField.getText() == null ? "" : releaseField.getText().trim();
                String status = statusField.getText() == null ? "" : statusField.getText().trim();
                String phase = phaseField.getText() == null ? "" : phaseField.getText().trim();

                if (itap.isEmpty() || app.isEmpty() || release.isEmpty() || status.isEmpty() || phase.isEmpty()) {
                    return null;
                }

                return new OnboardingRecord(itap, app, release, status, phase);
            }
            return null;
        });
    }
}
