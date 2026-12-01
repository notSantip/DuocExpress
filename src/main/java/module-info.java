module org.example.duocexpress {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.duocexpress to javafx.fxml;
    exports org.example.duocexpress;
}