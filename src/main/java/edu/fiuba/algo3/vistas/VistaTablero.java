package edu.fiuba.algo3.vistas;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.Observer;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.veks.Vek;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class VistaTablero implements Observer {
    Tablero tablero;
    Canvas canvas;
    Partida partida;
    private List<VistaCasilla> casillas = new ArrayList<>();

    public VistaTablero(Partida partida, Tablero tablero, Canvas canvas) {
        this.tablero = tablero;
        this.canvas = canvas;
        this.partida = partida;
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
        // Vuelvo a dibujar las casillas para que se vean las piezas encima de la seleccion
        for (VistaCasilla casilla: casillas) {
            if (partida.mechCoordenadaSeleccionada(casilla.obtenerCoordenada())) {
                casilla.resaltar(Color.DARKRED);
            }
            System.out.println("Coordenada es Selecta: " + partida.esCasillaSecundaria(casilla.obtenerCoordenada()));
            if (partida.esCasillaSecundaria(casilla.obtenerCoordenada())) {
                casilla.resaltar(Color.DARKGREEN);
            }
            if (partida.coordenadaEsObjetivoDeAlguno(casilla.obtenerCoordenada())) {
                casilla.resaltar(Color.RED);
            }
        }
    }

    @Override 
    public void update(Observable observable) {
        dibujar();
    }

}