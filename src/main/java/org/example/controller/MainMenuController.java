package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.Main;

public class MainMenuController {

    @FXML
    private void onRecepcionista(ActionEvent event) {
        cambiarEscena(event, "recepcionista-view.fxml", "Recepcionista - UQ");
    }

    @FXML
    private void onAdministrador(ActionEvent event) {
        cambiarEscena(event, "administrador-view.fxml", "Administrador - UQ");
    }

    private void cambiarEscena(ActionEvent event, String fxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxml));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}