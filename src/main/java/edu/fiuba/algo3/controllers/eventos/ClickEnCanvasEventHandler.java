package edu.fiuba.algo3.controllers.eventos;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.vistas.PanelBotones;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;


public class ClickEnCanvasEventHandler implements EventHandler<MouseEvent> {

    Canvas canvas;
    Partida partida;
    PanelBotones panelBotones;

    public ClickEnCanvasEventHandler(Canvas canvas, Partida partida, PanelBotones panelBotones) {
        this.canvas = canvas;
        this.partida = partida;
        this.panelBotones = panelBotones;
    }

    @Override 
    public void handle(MouseEvent e) {
        double x = e.getX();
        double y = e.getY();
        Coordenada coordenadaClick = obtenerCoordenadaClick(x, y);
        if (partida.hayMechEn(coordenadaClick)) {
            partida.seleccionarMechEn(coordenadaClick);
            panelBotones.deshabilitarBotonMover();
            panelBotones.deshabilitarBotonDeshacer();
            // panelBotones.deshabilitarBotonAtacar();
        } else {
            boolean hayMechSeleccionado = partida.hayMechSeleccionado();
            System.out.println("Click en coordenada: " + coordenadaClick + ", hay mech seleccionado: " + hayMechSeleccionado);
            if (hayMechSeleccionado) {
                panelBotones.habilitarBotonMover(coordenadaClick);
                // panelBotones.habilitarBotonAtacar(coordenadaClick);
            } else {
                partida.seleccionarMechEn(coordenadaClick);
                panelBotones.deshabilitarBotonMover();
                panelBotones.deshabilitarBotonDeshacer();
                // panelBotones.deshabilitarBotonAtacar();
            }
        } 
        partida.notificarTodos();
    }

    private Coordenada obtenerCoordenadaClick(double x, double y) {
        int fila = (int) (x / 60);
        int columna = (int) (y / 60);
        return new Coordenada(fila, columna);
    }

}