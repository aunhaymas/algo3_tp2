package edu.fiuba.algo3.vistas;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import javafx.scene.canvas.Canvas;

public class VistaTablero implements Observer {
    Tablero tablero;
    Canvas canvas;

    public VistaTablero(Tablero tablero, Canvas canvas, Observable observable) {
        this.tablero = tablero;
        this.canvas = canvas;
        observable.agregarObserver(this);
        for (Casilla casilla: tablero.iterarCasillas()) {
            VistaCasilla vistaCasilla = new VistaCasilla(casilla, canvas, observable);
        }
    }

    public void dibujar() {
    }

    @Override 
    public void update(Observable observable) {
        dibujar();
    }

}