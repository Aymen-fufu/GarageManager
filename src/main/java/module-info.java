module com.example.garagemanager {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires eu.hansolo.tilesfx;
    requires java.sql;
    requires jdk.jpackage;
    requires jdk.hotspot.agent;

    opens com.example.garagemanager to javafx.fxml;
    exports com.example.garagemanager;
}