module com.example.examen3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.examen3 to javafx.fxml;
    exports com.example.examen3;
}