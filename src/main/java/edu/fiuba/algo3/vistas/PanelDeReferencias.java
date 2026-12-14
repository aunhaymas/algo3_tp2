package edu.fiuba.algo3.vistas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;


public class PanelDeReferencias extends VBox {

    private static final double TAMANO_ICONO = 20;
    private static final double ICONO_REDONDEADO = 5;
    private static final double ANCHO_BORDE_OBJETIVO = 3;
    private static final String ESTILO_ETIQUETA = "-fx-font-size: 15px;";

    public PanelDeReferencias(){
        super(12);
        this.setAlignment(Pos.CENTER_LEFT);
        this.setPadding(new Insets(10));

        this.getChildren().addAll(
            crearItem (Color.DODGERBLUE, "Agua"),
            crearItem(Color.GREENYELLOW, "Ácido"),
            crearItem(Color.LIGHTGRAY, "Edificio"),
            crearItem(Color.MAROON, "Montaña"),
            crearItem(Color.RED, "Emergencia"),
            crearIconoRecuadroConBordeRojo("Mira Objetivo de VEK")
            );
    }

    private HBox crearRenglonDeInformacionDeReferencia(Rectangle icono, String texto) {
        Label etiqueta = new Label(texto);
        etiqueta.setTextFill(Color.WHITE);
        etiqueta.setStyle(ESTILO_ETIQUETA);

        HBox fila = new HBox(10, icono, etiqueta);
        fila.setAlignment(Pos.CENTER_LEFT);
        return fila;
    }

    private Rectangle crearRectanguloIconoRelleno() {
        Rectangle rectangulo = new Rectangle(TAMANO_ICONO, TAMANO_ICONO);
        rectangulo.setArcWidth(ICONO_REDONDEADO);
        rectangulo.setArcHeight(ICONO_REDONDEADO);
        return rectangulo;
    }

    private HBox crearItem(Color color, String texto) {
        Rectangle icono = crearRectanguloIconoRelleno();
        icono.setFill(color);
        return crearRenglonDeInformacionDeReferencia(icono, texto);
    }

    private HBox crearIconoRecuadroConBordeRojo(String texto) {
        Rectangle icono = crearRectanguloIconoRelleno();
        icono.setFill(Color.TRANSPARENT);
        icono.setStroke(Color.RED);
        icono.setStrokeWidth(ANCHO_BORDE_OBJETIVO);
        return crearRenglonDeInformacionDeReferencia(icono, texto);
    }

}
