package edu.fiuba.algo3.vistas;

import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;

public class AlertBox {

    public static void display(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Hubo un error");
        alert.setHeaderText(null);
        alert.setGraphic(null);
        alert.setContentText(message);

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.setStyle("-fx-font-size: 16px; -fx-alignment: center;");
    
        alert.showAndWait();
    }
    
}
