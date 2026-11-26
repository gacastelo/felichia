package dev.gacastelo.felichia.util;

import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class PasswordViewer {

    public static void switchVisibility(PasswordField passwordField, TextField textField) {
        if (passwordField.isVisible()) {
            passwordField.setVisible(false);
            textField.setText(passwordField.getText());
            textField.setManaged(true);
            textField.setVisible(true);
        } else {
            textField.setVisible(false);
            textField.setManaged(false);
            passwordField.setText(textField.getText());
            passwordField.setVisible(true);
        }
    }
}
