
package dev.gacastelo.felichia.controller;

import dev.gacastelo.felichia.Modal;
import dev.gacastelo.felichia.model.Data;
import dev.gacastelo.felichia.navigation.Navigator;
import dev.gacastelo.felichia.util.ClipboardUtils;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;


public class MainController implements Initializable {

    @FXML private TextField searchInput;

    @FXML private TableView<Data> senhasTable;

    @FXML private TableColumn<Data, String> siteColumn;
    @FXML private TableColumn<Data, String> usuarioColumn;
    @FXML private TableColumn<Data, String> modificacaoColumn;

    @FXML private Label totalSenhasLabel;

    private ObservableList<Data> lista;
    private FilteredList<Data> listaFiltrada;

    @FXML
    private void onPesquisar(KeyEvent event) {
        String pesquisa = searchInput.getText().toLowerCase().trim();

        listaFiltrada.setPredicate(data -> {
            if (pesquisa.isEmpty()) {
                return true;
            }

            return data.getSite().toLowerCase().contains(pesquisa)
                    || data.getUsername().toLowerCase().contains(pesquisa);
        });
    }

    @FXML
    private void onAdicionar() throws Exception {
        Modal modal = new Modal(
                (Stage) searchInput.getScene().getWindow(),
                "css/modalSenha.css"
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
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(searchInput.getScene().getWindow());
        alert.setTitle("Remover Senha");
        alert.initModality(Modality.WINDOW_MODAL);
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isEmpty()){
            return;
        }

        if (result.get() == ButtonType.CANCEL){
            return;
        }
        if (result.get() == ButtonType.OK) {
            System.out.println("Senha removida com sucesso!");
        }
    }

    @FXML
    private void onAlterar() throws Exception {
        Modal modal = new Modal(
                (Stage) searchInput.getScene().getWindow(),
                "css/modalSenha.css"
        );

        modal.setContent(
                FXMLLoader.load(
                        Objects.requireNonNull(getClass().getResource("/dev/gacastelo/felichia/view/ModalAlterarSenha.fxml"))
                )
        );
        modal.setSize(500, 600);
        modal.abrir();
    }

    @FXML
    private void onAtualizar() {
        senhasTable.setItems(listaFiltrada);
        totalSenhasLabel.setText(listaFiltrada.size() + " senhas");
    }

    @FXML
    private void onCopiarSenha() {
       Data d = senhasTable.getSelectionModel().getSelectedItem();
        ClipboardUtils.copyToClipboard(d.getSenha());
    }

    @FXML
    private void onCopiarUsuario() {
        Data d = senhasTable.getSelectionModel().getSelectedItem();
        ClipboardUtils.copyToClipboard(d.getUsername());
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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        siteColumn.setCellValueFactory(new PropertyValueFactory<>("site"));
        usuarioColumn.setCellValueFactory(new PropertyValueFactory<>("username"));

        modificacaoColumn.setCellValueFactory(cell -> {
            LocalDateTime data = cell.getValue().getUpdated_at();
            return new ReadOnlyStringWrapper(
                    data != null ? data.format(DateTimeFormatter.ofPattern("HH:mm:ss dd/MM/yyyy")) : ""
            );
        });
        lista = FXCollections.observableArrayList();

        lista.add(new Data("google", "gab", "asd"));
        lista.add(new Data("yout", "sad", "dddddd"));

        listaFiltrada = new FilteredList<>(lista, p -> true);

        onAtualizar();
    }
}
