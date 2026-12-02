package edu.fiuba.algo3.vistas.eventos;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;


public class ClickEnCanvasEventHandler implements EventHandler<MouseEvent> {

    Canvas canvas;
    Partida partida;

    public ClickEnCanvasEventHandler(Canvas canvas, Partida partida) {
        this.canvas = canvas;
        this.partida = partida;
    }

    @Override 
    public void handle(MouseEvent e) {
        double x = e.getX();
        double y = e.getY();
        Coordenada coordenadaClick = obtenerCoordenadaClick(x, y);
        partida.seleccionarMechEn(coordenadaClick);
        partida.notificarTodos();
    }

    private Coordenada obtenerCoordenadaClick(double x, double y) {
        int fila = (int) (x / 60);
        int columna = (int) (y / 60);
        return new Coordenada(fila, columna);
    }

}