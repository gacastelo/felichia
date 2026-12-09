    package dev.gacastelo.felichia;

    import dev.gacastelo.felichia.controller.ModalController;
    import javafx.fxml.FXMLLoader;
    import javafx.scene.Node;
    import javafx.scene.Scene;
    import javafx.stage.Stage;
    import javafx.stage.Modality;
    import javafx.stage.StageStyle;

    import java.util.Objects;

    public class Modal {

        private final ModalController controller;

        private double xOffset = 0;
        private double yOffset = 0;


        public Modal(Stage owner, String cssPath) throws Exception {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("view/Modal.fxml")
            );

            Node root = loader.load();

            controller = loader.getController();

            Stage stage = new Stage();
            stage.initOwner(owner);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initStyle(StageStyle.UNDECORATED);
            tornarJanelaMovel(stage, root);
            stage.setResizable(false);
            stage.setMaximized(false);
            stage.setTitle("Felichia");

            stage.setScene(new Scene((javafx.scene.Parent) root));

            controller.configurar(stage);

            stage.getScene().getStylesheets().add(
                    Objects.requireNonNull(getClass().getResource(cssPath)).toExternalForm()
            );
        }

        public void setContent(Node content) {
            controller.setContent(content);
        }

        public void setSize(double width, double height) {
            controller.setSize(width, height);
        }

        public void abrir() {
            controller.abrir();
        }

        public void fechar() {
            controller.fechar();
        }

        private void tornarJanelaMovel(Stage stage, Node root) {
            root.setOnMousePressed(event -> {
                xOffset = event.getSceneX();
                yOffset = event.getSceneY();
            });

            root.setOnMouseDragged(event -> {
                stage.setX(event.getScreenX() - xOffset);
                stage.setY(event.getScreenY() - yOffset);
            });
        }
    }

