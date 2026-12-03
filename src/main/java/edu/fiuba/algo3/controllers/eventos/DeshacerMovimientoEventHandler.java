package edu.fiuba.algo3.controllers.eventos;

import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;


public class DeshacerMovimientoEventHandler implements EventHandler<ActionEvent> {

    Partida partida;

    public DeshacerMovimientoEventHandler(Partida partida) {
        this.partida = partida;
    }

    @Override 
    public void handle(ActionEvent e) {
        partida.deshacerMovimiento();
        partida.notificarTodos();
    }

}