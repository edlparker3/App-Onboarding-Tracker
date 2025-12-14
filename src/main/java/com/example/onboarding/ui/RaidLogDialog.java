package com.example.onboarding.ui;

import com.example.onboarding.model.RaidLogEntry;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class RaidLogDialog extends Dialog<RaidLogEntry> {

    private final RaidLogEntry entry;

    public RaidLogDialog(RaidLogEntry existing, List<String> categories, List<String> priorities, List<String> areas) {
        this.entry = existing != null ? existing : new RaidLogEntry();

        setTitle(existing == null ? "Add RAID Entry" : "Edit RAID Entry");
        setHeaderText(existing == null ? "Capture a new RAID log entry" : "Update RAID log entry");
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        ComboBox<String> categoryField = new ComboBox<>(FXCollections.observableArrayList(categories));
        categoryField.setEditable(true);
        if (entry.getCategory() != null) {
            if (!categories.contains(entry.getCategory())) {
                categoryField.getItems().add(entry.getCategory());
            }
            categoryField.setValue(entry.getCategory());
        }

        ComboBox<String> priorityField = new ComboBox<>(FXCollections.observableArrayList(priorities));
        priorityField.setEditable(true);
        if (entry.getPriority() != null) {
            if (!priorities.contains(entry.getPriority())) {
                priorityField.getItems().add(entry.getPriority());
            }
            priorityField.setValue(entry.getPriority());
        }

        ComboBox<String> areaField = new ComboBox<>(FXCollections.observableArrayList(areas));
        areaField.setEditable(true);
        if (entry.getArea() != null) {
            if (!areas.contains(entry.getArea())) {
                areaField.getItems().add(entry.getArea());
            }
            areaField.setValue(entry.getArea());
        }
        //TextField areaField = new TextField(entry.getArea());
        TextField appField = new TextField(entry.getApplicationName());

        TextArea descriptionField = new TextArea(entry.getDescription());
        descriptionField.setPrefRowCount(3);
        TextArea actionPlanField = new TextArea(entry.getActionPlan());
        actionPlanField.setPrefRowCount(3);
        TextField ownerField = new TextField(entry.getOwner());

        DatePicker identifiedPicker = new DatePicker(entry.getIdentifiedDate());
        DatePicker duePicker = new DatePicker(entry.getDueDate());

        TextField statusField = new TextField(entry.getStatus());
        TextArea commentsField = new TextArea(entry.getComments());
        commentsField.setPrefRowCount(2);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 15, 10, 15));

        int row = 0;
        grid.addRow(row++, new Label("Category"), categoryField);
        grid.addRow(row++, new Label("Priority"), priorityField);
        grid.addRow(row++, new Label("Area"), areaField);
        grid.addRow(row++, new Label("Application"), appField);
        grid.addRow(row++, new Label("Description"), descriptionField);
        grid.addRow(row++, new Label("Action Plan"), actionPlanField);
        grid.addRow(row++, new Label("Owner"), ownerField);
        grid.addRow(row++, new Label("Identified"), identifiedPicker);
        grid.addRow(row++, new Label("Due"), duePicker);
        grid.addRow(row++, new Label("Status"), statusField);
        grid.addRow(row, new Label("Comments"), commentsField);

        getDialogPane().setContent(grid);

        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                String category = categoryField.getEditor().getText();
                String priority = priorityField.getEditor().getText();
                String area = areaField.getEditor().getText();

                if (category == null || category.trim().isEmpty()
                        || priority == null || priority.trim().isEmpty()
                        || isBlank(appField) || isBlank(descriptionField) || isBlank(statusField)) {
                    return null;
                }
                entry.setCategory(category.trim());
                entry.setPriority(priority.trim());
                entry.setArea(area.trim());
                entry.setApplicationName(appField.getText().trim());
                entry.setDescription(descriptionField.getText().trim());
                entry.setActionPlan(trim(actionPlanField));
                entry.setOwner(trim(ownerField));
                entry.setIdentifiedDate(identifiedPicker.getValue());
                entry.setDueDate(duePicker.getValue());
                entry.setStatus(statusField.getText().trim());
                entry.setComments(trim(commentsField));
                return entry;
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
