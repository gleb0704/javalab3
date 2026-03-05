package com.example.lab3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import java.io.File;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view.fxml"));
        Scene scene = new Scene(loader.load());

        Controller controller = loader.getController();

        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Выберите папку с изображениями");
        File selectedDirectory = directoryChooser.showDialog(stage);

        if (selectedDirectory != null) {
            controller.init(selectedDirectory);
            stage.setTitle("Просмотр изображений: " + selectedDirectory.getName());
            stage.setScene(scene);
            stage.show();
        } else {
            System.out.println("Папка не выбрана. Выход.");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        launch();
    }
}