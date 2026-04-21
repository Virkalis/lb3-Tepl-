package com.example.teplitsa;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TeplitsaApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                TeplitsaApp.class.getResource("/com/example/teplitsa/teplitsa-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 650, 500);
        stage.setTitle("🌱 Теплица - Система управления временем");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}