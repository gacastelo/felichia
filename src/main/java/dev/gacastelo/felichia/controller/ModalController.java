
package dev.gacastelo.felichia.controller;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class ModalController {

    @FXML
    private StackPane container;

    private Stage stage;

    public void configurar(Stage stage) {
        this.stage = stage;
    }

    public void setContent(Node content) {
        container.getChildren().setAll(content);
    }

    public void abrir() {
        stage.showAndWait();
    }

    public void fechar() {
        stage.close();
    }

    public void setSize(double width, double height) {
        stage.setWidth(width);
        stage.setHeight(height);
    }
}
