package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.model.Gimnasio;

public class Main extends Application {

    private static Gimnasio gimnasio;

    public static Gimnasio getGimnasio() {
        return gimnasio;
    }

    @Override
    public void start(Stage stage) throws Exception {
        gimnasio = new Gimnasio("900123", "UQ", "Calle 1", "3000000000", "info@uq.com");

        FXMLLoader loader = new FXMLLoader(Main.class.getResource("menu.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Gimnasio UQ");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
