package com.example.onboarding.ui;

import com.example.onboarding.model.AccessLevel;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class UserEditorDialog extends Dialog<UserFormResult> {

    public UserEditorDialog() {
        setTitle("Add User");
        setHeaderText("Create a new user and assign access level");
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        TextField usernameField = new TextField();
        usernameField.setPromptText("username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("password");

        ComboBox<AccessLevel> roleField = new ComboBox<>(FXCollections.observableArrayList(AccessLevel.values()));
        roleField.getSelectionModel().select(AccessLevel.READ_ONLY);

        TextField firstnameField = new TextField();
        usernameField.setPromptText("firstname");

        TextField lastnameField = new TextField();
        usernameField.setPromptText("lastname");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 15, 10, 15));

        grid.addRow(0, new Label("Username"), usernameField);
        grid.addRow(1, new Label("Password"), passwordField);
        grid.addRow(2, new Label("Access"), roleField);
        grid.addRow(3, new Label("First Name"), firstnameField);
        grid.addRow(4, new Label("Last Name"), lastnameField);

        getDialogPane().setContent(grid);

        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                String username = usernameField.getText() == null ? "" : usernameField.getText().trim();
                String password = passwordField.getText() == null ? "" : passwordField.getText().trim();
                AccessLevel access = roleField.getValue();
                String firstname = passwordField.getText() == null ? "" : firstnameField.getText().trim();
                String lastname = passwordField.getText() == null ? "" : lastnameField.getText().trim();
                if (username.isEmpty() || password.isEmpty() || access == null) {
                    return null;
                }
                return new UserFormResult(username, password, access, firstname, lastname);
            }
            return null;
        });
    }
}
