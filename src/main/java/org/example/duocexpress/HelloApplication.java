package org.example.duocexpress;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista-principal.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 850, 550);
        Image icono = new Image(getClass().getResourceAsStream("/imagenes/Logo_DuocUC.png"));
        stage.getIcons().add(icono);
        stage.setTitle("DuocExpress - Sistema y gestión de envíos");
        stage.setScene(scene);
        stage.show();
    }
}
