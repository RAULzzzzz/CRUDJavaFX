module CRUDJavaFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens controlador to javafx.fxml;
    opens clases to javafx.fxml;
    opens modelo to javafx.base;

    exports controlador;
    exports com.mycompany.crudjavafx;
}
