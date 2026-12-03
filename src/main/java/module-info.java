
module org.example.duocexpress {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens org.example.duocexpress to javafx.fxml;
    opens org.example.duocexpress.controller to javafx.fxml;
    opens org.example.duocexpress.model to javafx.base;

    exports org.example.duocexpress;
    exports org.example.duocexpress.controller;
}
