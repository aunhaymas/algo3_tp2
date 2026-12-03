package edu.fiuba.algo3.vistas;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.Observer;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.veks.Vek;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class VistaTablero implements Observer {
    Tablero tablero;
    Canvas canvas;
    private List<VistaCasilla> casillas = new ArrayList<>();

    public VistaTablero(Tablero tablero, Canvas canvas) {
        this.tablero = tablero;
        this.canvas = canvas;
        for (Casilla casilla: tablero.iterarCasillas()) {
            VistaCasilla vistaCasilla = new VistaCasilla(casilla, canvas);
            casillas.add(vistaCasilla);
        }
    }

    public void dibujar() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (VistaCasilla casilla: casillas) {
            casilla.dibujar();
        }
    }

    @Override 
    public void update(Observable observable) {
        dibujar();
    }

}