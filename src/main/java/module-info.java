module dev.gacastelo.felichia {
    requires javafx.controls;
    requires javafx.fxml;
    opens dev.gacastelo.felichia to javafx.fxml;
    exports dev.gacastelo.felichia;
    exports dev.gacastelo.felichia.Controller;
    opens dev.gacastelo.felichia.Controller to javafx.fxml;
}