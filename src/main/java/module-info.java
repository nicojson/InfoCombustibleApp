module tecnm.celaya.edu.mx.infocombustibleapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires kotlin.stdlib;


    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.sql;

    opens tecnm.celaya.edu.mx.infocombustibleapp to javafx.fxml;
    exports tecnm.celaya.edu.mx.infocombustibleapp;

    // Se abre el paquete de modulos a javafx.base para permitir la reflexión del PropertyValueFactory
    opens tecnm.celaya.edu.mx.infocombustibleapp.modules to javafx.base;
    exports tecnm.celaya.edu.mx.infocombustibleapp.modules;
}