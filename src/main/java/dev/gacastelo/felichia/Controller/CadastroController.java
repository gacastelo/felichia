
package dev.gacastelo.felichia.Controller;

import dev.gacastelo.felichia.navigation.Navigator;
import dev.gacastelo.felichia.util.PasswordViewer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CadastroController {

    @FXML
    private Label messageText;

    @FXML
    private TextField usernameInput;

    // Senha
    @FXML
    private PasswordField passwordInput;

    @FXML
    private TextField passwordInputVisible;

    @FXML
    private PasswordField passwordInput1;

    @FXML
    private TextField passwordInputVisible1;

    @FXML
    private void togglePasswordVisibility(ActionEvent event) {
        PasswordViewer.switchVisibility(
                passwordInput,
                passwordInputVisible
        );
    }

    @FXML
    private void togglePasswordVisibility1(ActionEvent event) {
        PasswordViewer.switchVisibility(
                passwordInput1,
                passwordInputVisible1
        );
    }

    @FXML
    private void onCadastroClick(ActionEvent event) {

        String username = usernameInput.getText();

        String password = passwordInput.isVisible()
                ? passwordInput.getText()
                : passwordInputVisible.getText();

        String confirmPassword = passwordInput1.isVisible()
                ? passwordInput1.getText()
                : passwordInputVisible1.getText();

        if (username.isBlank() ||
                password.isBlank() ||
                confirmPassword.isBlank()) {

            messageText.setText("Preencha todos os campos!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            messageText.setText("As senhas não coincidem!");
            return;
        }

        messageText.setText("Cadastro realizado com sucesso!");

    }

    @FXML
    private void onVoltarClick(ActionEvent event) {
        usernameInput.clear();
        passwordInput.clear();
        passwordInputVisible.clear();
        passwordInput1.clear();
        passwordInputVisible1.clear();

        Navigator.navigate("login-view.fxml");
    }
}
