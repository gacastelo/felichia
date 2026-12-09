package dev.gacastelo.felichia.controller;

import dev.gacastelo.felichia.util.ClipboardUtils;
import dev.gacastelo.felichia.util.PasswordGenerator;
import dev.gacastelo.felichia.util.PasswordViewer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;


public abstract class SenhaController {
    public TextField txtSite;
    public TextField txtUsuario;
    public PasswordField txtSenha;
    public TextField txtSenhaVisible;
    public TextField txtTamanho;
    public CheckBox cbMaiusculas;
    public CheckBox cbMinusculas;
    public CheckBox cbNumeros;
    public CheckBox cbEspeciais;
    public Button btnGerar;
    public Button btnOlho;
    public Button btnCancelar;
    public Button btnSalvar;
    public Button btnCopiar;
    public Label message;
    public Label title;

    @FXML
    public void alternarVisibilidade(ActionEvent actionEvent) {
        PasswordViewer.switchVisibility(
                txtSenha,
                txtSenhaVisible
        );
    }

    @FXML
    public void gerarSenha(ActionEvent actionEvent) {
        if (!txtTamanhoValido()){
            return;
        }
        String senha = PasswordGenerator.generatePassword(Integer.parseInt(txtTamanho.getText().trim()), cbMaiusculas.isSelected(), cbMinusculas.isSelected(), cbNumeros.isSelected(), cbEspeciais.isSelected());
        txtSenha.setText(senha);
        txtSenhaVisible.setText(senha);
        message.setText("Senha gerada com sucesso!");
    }

    @FXML
    public void salvar(ActionEvent actionEvent) {
    }

    @FXML
    private void cancelar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }
    @FXML
    public void copiarSenha(ActionEvent actionEvent) {
        if (txtSenha.isVisible()) {
            ClipboardUtils.copyToClipboard(txtSenha.getText());
        } else {
            ClipboardUtils.copyToClipboard(txtSenhaVisible.getText());
        }
    }

    @FXML
    public void verifyTxtTamanho(KeyEvent keyEvent) {
        txtTamanhoValido();
    }

    private boolean txtTamanhoValido() {
        message.setText("");

        if (txtTamanho.getText().isEmpty() || Integer.parseInt(txtTamanho.getText().trim()) < 8) {
            message.setText("Tamanho deve ser no mínimo 8 caracteres");
            return false;
        }
        if (Integer.parseInt(txtTamanho.getText().trim()) > 512) {
            message.setText("Tamanho deve ser no máximo 512 caracteres");
            return false;
        }
        if (!(cbMaiusculas.isSelected() || cbMinusculas.isSelected() || cbNumeros.isSelected() || cbEspeciais.isSelected())) {
            message.setText("Deve ser selecionado pelo menos um tipo de caractere");
            return false;
        }
        return true;
    }

    protected void setTitle(String title) {
        this.title.setText(title);
    }
}
