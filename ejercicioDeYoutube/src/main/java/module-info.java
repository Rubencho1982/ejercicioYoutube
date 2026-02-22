module co.uniquindio.poo.ejerciciodeyoutube {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.desktop;

    opens co.uniquindio.poo.ejerciciodeyoutube to javafx.fxml;
    exports co.uniquindio.poo.ejerciciodeyoutube;
}