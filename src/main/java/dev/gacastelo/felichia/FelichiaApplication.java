package dev.gacastelo.felichia;

import dev.gacastelo.felichia.navigation.Navigator;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class FelichiaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Navigator.setStage(stage);

        stage.setTitle("Felichia - Login");

        stage.setMinWidth(800);
        stage.setMinHeight(600);
        stage.setFullScreenExitHint("");
        stage.setFullScreen(true);

        Navigator.navigate("login-view.fxml");

        stage.show();
    }
}
