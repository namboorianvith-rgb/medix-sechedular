package org;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/register.fxml"));

        if (loader.getLocation() == null) {
            System.out.println("❌ FXML file not found!");
            return;
        }

        Scene scene = new Scene(loader.load(), 600, 500);
        stage.setTitle("MEDIX Scheduler");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
