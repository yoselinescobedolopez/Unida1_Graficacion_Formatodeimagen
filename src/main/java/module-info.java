module com.yoselinsystems.imagenes {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.yoselinsystems.imagenes to javafx.fxml;
    exports com.yoselinsystems.imagenes;
    exports com.yoselinsystems.imagenes.controller;
    opens com.yoselinsystems.imagenes.controller to javafx.fxml;
}