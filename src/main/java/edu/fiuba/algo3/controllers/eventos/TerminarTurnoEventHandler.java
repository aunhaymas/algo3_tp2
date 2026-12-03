package edu.fiuba.algo3.controllers.eventos;

import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class TerminarTurnoEventHandler implements EventHandler<ActionEvent> {
    private final Partida partida;

    public TerminarTurnoEventHandler(Partida partida) {
        this.partida = partida;
    }

    @Override
    public void handle(ActionEvent e) {
        this.partida.terminarTurno();
    }
}