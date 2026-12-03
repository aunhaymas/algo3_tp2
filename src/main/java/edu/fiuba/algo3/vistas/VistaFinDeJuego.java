package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.net.URL;
import javafx.scene.paint.Color;

public class VistaFinDeJuego extends VBox {

    public VistaFinDeJuego(Stage stage, Partida partida) {
        this.setSpacing(15);
        this.setAlignment(Pos.CENTER);
        this.configurarFondo();

        String titulo = partida.sePerdio() ? "DERROTA" : "VICTORIA";
        Label labelResultado = new Label(titulo);
        Label labelVeks = new Label("Vek eliminados: " + partida.cantidadVeksEliminados());
        Label labelRed = new Label("Red Eléctrica final: " + partida.energiaRedActual());

        labelRed.setTextFill(Color.WHITE);
        labelResultado.setTextFill(Color.WHITE);
        labelVeks.setTextFill(Color.WHITE);

        Button botonSalir = new Button("Salir");
        botonSalir.setOnAction(e -> stage.close());

        this.getChildren().addAll(labelResultado, labelVeks, labelRed, botonSalir);
    }

    private void configurarFondo() {
        URL recurso = getClass().getResource("/fondo.jpg");

        if (recurso != null) {
            Image imagen = new Image(recurso.toExternalForm());
            BackgroundSize tamano = new BackgroundSize(100, 100, true, true, true, true);
            BackgroundImage fondo = new BackgroundImage(
                    imagen,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    tamano
            );
            this.setBackground(new Background(fondo));
        } else {
            this.setStyle("-fx-background-color: linear-gradient(to bottom, #1b263b, #0d1b2a);");
        }
    }
}