package dev.gacastelo.felichia.navigation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Navigator {

    private static Stage stage;

    private static final String CSS =
            "/dev/gacastelo/felichia/css/origin.css";

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void navigate(String fxml) {
        try {
            URL fxmlUrl = Navigator.class.getResource(
                    "/dev/gacastelo/felichia/" + "view/" + fxml
            );

            if (fxmlUrl == null) {
                throw new IllegalArgumentException(
                        "FXML não encontrado: " + "view/" + fxml
                );
            }

            URL cssUrl = Navigator.class.getResource(CSS);

            if (cssUrl == null) {
                throw new IllegalArgumentException(
                        "CSS não encontrado: " + CSS
                );
            }

            Parent root = FXMLLoader.load(fxmlUrl);

            if (stage.getScene() == null) {
                stage.setScene(new Scene(root));
            } else {
                stage.getScene().setRoot(root);
            }

            stage.getScene().getStylesheets().clear();
            stage.getScene().getStylesheets().add(
                    cssUrl.toExternalForm()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
