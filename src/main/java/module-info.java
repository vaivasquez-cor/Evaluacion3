module cl.duoc.tallerbicicletas {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.tallerbicicletas to javafx.fxml;
    exports cl.duoc.tallerbicicletas;

    opens cl.duoc.tallerbicicletas.model to javafx.fxml;
    exports cl.duoc.tallerbicicletas.model;

    opens cl.duoc.tallerbicicletas.controller to javafx.fxml;
    exports cl.duoc.tallerbicicletas.controller;
}