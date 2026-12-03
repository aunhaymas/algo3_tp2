package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.net.URL;


public class ContenedorBienvenido extends VBox {

    Scene escenaSiguiente;
    Stage stage;

    public ContenedorBienvenido(Stage stage, Scene escenaSiguiente) {
        super();
        this.stage = stage;
        this.configurarFondo();

        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(25));

        Label label = new Label("Into the Beach!");
        label.setTextFill(Color.BLUEVIOLET);
        label.setFont(Font.font("Comic Sans", FontWeight.BOLD, 18));

        Button entrar = new Button();
        entrar.setText("Entrar");

        BotonEntrarEventHandler botonEntrarEventHandler = new BotonEntrarEventHandler(stage, escenaSiguiente);
        entrar.setOnAction(botonEntrarEventHandler);

        this.getChildren().setAll(label, entrar);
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