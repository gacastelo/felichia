
package dev.gacastelo.felichia.Controller;

import dev.gacastelo.felichia.FelichiaApplication;
import dev.gacastelo.felichia.navigation.Navigator;
import dev.gacastelo.felichia.util.PasswordViewer;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameInput;

    @FXML
    private PasswordField passwordInput;

    @FXML
    private TextField passwordInputVisible;

    @FXML
    private Label messageText;

    // Mostrar ou ocultar senha
    @FXML
    private void togglePasswordVisibility(ActionEvent event) {

        PasswordViewer.switchVisibility(
                passwordInput,
                passwordInputVisible
        );

    }

    // Entrar
    @FXML
    private void onLoginClick(ActionEvent event) {

        String username = usernameInput.getText();

        String password = passwordInput.isVisible()
                ? passwordInput.getText()
                : passwordInputVisible.getText();

        if (username.isBlank() || password.isBlank()) {

            messageText.setText(
                    "Preencha todos os campos!"
            );

            return;
        }

        // Futuramente vamos integrar com o banco de dados
        messageText.setText(
                "Validando usuário..."
        );
        Navigator.navigate("main-view.fxml");

    }

    @FXML
    private void onCadastroClick(ActionEvent event) {
        Navigator.navigate("cadastro-view.fxml");
    }

    public void onSairClick(ActionEvent actionEvent) {
        Platform.exit();
    }
}
