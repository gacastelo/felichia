
package dev.gacastelo.felichia.Controller;

import dev.gacastelo.felichia.Modal;
import dev.gacastelo.felichia.navigation.Navigator;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;


public class MainController {

    @FXML private TextField searchInput;

    @FXML private TableView<?> senhasTable;

    @FXML private TableColumn<?, ?> siteColumn;
    @FXML private TableColumn<?, ?> usuarioColumn;
    @FXML private TableColumn<?, ?> modificacaoColumn;

    @FXML private Label totalSenhasLabel;

    @FXML
    private void onPesquisar(KeyEvent event) {
        // Futuramente filtrar a tabela
    }

    @FXML
    private void onAdicionar() throws Exception {
        Modal modal = new Modal(
                (Stage) searchInput.getScene().getWindow(),
                "css/adicionarSenha.css"
        );

        modal.setContent(
                FXMLLoader.load(
                        Objects.requireNonNull(getClass().getResource("/dev/gacastelo/felichia/view/ModalAdicionarSenha.fxml"))
                )
        );
        modal.setSize(500, 600);
        modal.abrir();
    }

    @FXML
    private void onRemover() {
        // Remover senha selecionada
    }

    @FXML
    private void onAlterar() {
        // Alterar senha selecionada
    }

    @FXML
    private void onAtualizar() {
        // Atualizar dados da tabela
    }

    @FXML
    private void onCopiarSenha() {
        // Copiar senha selecionada
    }

    @FXML
    private void onCopiarUsuario() {
        // Copiar usuário selecionado
    }

    @FXML
    private void onBackup() {
        // Gerar backup
    }

    @FXML
    private void onTemas() {
        // Alternar tema
    }

    @FXML
    private void onVoltar() {
        Navigator.navigate("login-view.fxml");
    }
}
