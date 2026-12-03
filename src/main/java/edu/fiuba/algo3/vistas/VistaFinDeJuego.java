package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VistaFinDeJuego extends VBox {

    public VistaFinDeJuego(Stage stage, Partida partida) {
        this.setSpacing(15);
        this.setAlignment(Pos.CENTER);

        String titulo = partida.sePerdio() ? "DERROTA" : "VICTORIA";
        Label labelResultado = new Label(titulo);
        Label labelVeks = new Label("Vek eliminados: " + partida.cantidadVeksEliminados());
        Label labelRed = new Label("Red Eléctrica final: " + partida.energiaRedActual());

        Button botonSalir = new Button("Salir");
        botonSalir.setOnAction(e -> stage.close());

        this.getChildren().addAll(labelResultado, labelVeks, labelRed, botonSalir);
    }
}