module dev.gacastelo.felichia {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    opens dev.gacastelo.felichia to javafx.fxml;
    exports dev.gacastelo.felichia;
    exports dev.gacastelo.felichia.controller;
    exports dev.gacastelo.felichia.model;
    opens dev.gacastelo.felichia.controller to javafx.fxml;
    opens dev.gacastelo.felichia.model to javafx.fxml;
}