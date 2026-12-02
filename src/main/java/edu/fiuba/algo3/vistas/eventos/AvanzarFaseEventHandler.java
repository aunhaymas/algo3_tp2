package edu.fiuba.algo3.vistas.eventos;

import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.empujes.Norte;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;


public class AvanzarFaseEventHandler implements EventHandler<ActionEvent> {

    Partida partida;
    Tablero tablero;
    Mech mech;

    public AvanzarFaseEventHandler(Partida partida) {
        this.partida = partida;
    }

    @Override 
    public void handle(ActionEvent e) {
        for (int i = 0; i < 4; i++) {
            partida.avanzarFase();
            partida.notificarTodos();
        }
    }

}