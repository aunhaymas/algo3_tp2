package edu.fiuba.algo3.vistas.eventos;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.vistas.Observable;
import edu.fiuba.algo3.vistas.VistaPieza;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;


public class ClickEnCanvasEventHandler implements EventHandler<MouseEvent> {

    Canvas canvas;
    Observable observable;

    public ClickEnCanvasEventHandler(Canvas canvas, Observable observable) {
        this.canvas = canvas;
        this.observable = observable;
    }

    @Override 
    public void handle(MouseEvent e) {
        double x = e.getX();
        double y = e.getY();
        Coordenada coordenadaClick = obtenerCoordenadaClick(x, y);
        observable.seleccionarMechEn(coordenadaClick);
        observable.notificarTodos();
    }

    private Coordenada obtenerCoordenadaClick(double x, double y) {
        int fila = (int) (x / 60);
        int columna = (int) (y / 60);
        return new Coordenada(fila, columna);
    }

}