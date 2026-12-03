package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.terrenos.Suelo;
import edu.fiuba.algo3.modelo.terrenos.Acido;
import edu.fiuba.algo3.modelo.terrenos.Agua;
import edu.fiuba.algo3.modelo.terrenos.Edificio;
import edu.fiuba.algo3.modelo.terrenos.Montaña;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class VistaCasilla {
    Casilla casilla;
    Coordenada coordenada;
    Canvas canvas;
    VistaPieza vistaPieza;
    public VistaCasilla(Casilla casilla, Canvas canvas) {
        this.casilla = casilla;
        this.coordenada = casilla.getCoordenada();
        this.canvas = canvas;
    }

    public void dibujar() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(getColor());
        gc.fillRect(getCoordenadaX(),getCoordenadaY(), 60, 60);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(5);
        gc.strokeRect(getCoordenadaX(),getCoordenadaY(), 60, 60);
        if (casilla.estaLibre() || casilla.esEmergencia()) {
            this.vistaPieza = null;
        } else {
            this.vistaPieza = new VistaPieza(casilla.obtenerPieza(), canvas);
            this.vistaPieza.dibujar(coordenada);
        }
    }

    public Paint getColor() {
        if (casilla.esEmergencia()) {
            return Color.RED;
        }
        else if (casilla.getTerreno() instanceof Suelo) {
            return Color.WHEAT;
        }
        else if (casilla.getTerreno() instanceof Agua) {
            return Color.DEEPSKYBLUE;
        }
        else if (casilla.getTerreno() instanceof Acido) {
            return Color.GREENYELLOW;
        }
        else if (casilla.getTerreno() instanceof Edificio) {
            return Color.DARKGRAY;
        }
        else if (casilla.getTerreno() instanceof Montaña) {
            return Color.BROWN;
        } else {
            return Color.GRAY;
        }
    } 

    public int getCoordenadaX() {
        return (coordenada.getX())*60;
    }

    public int getCoordenadaY() {
        return (coordenada.getY())*60;
    }

    public void resaltar(Color color) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setStroke(color);
        gc.setLineWidth(10);
        gc.strokeRect(getCoordenadaX(),getCoordenadaY(), 60, 60);
    }

    public Coordenada obtenerCoordenada() {
        return this.coordenada;
    }

}