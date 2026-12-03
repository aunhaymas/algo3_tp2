package edu.fiuba.algo3.controllers.eventos;

import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.vistas.PanelBotones;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;


public class MoverMechEventHandler implements EventHandler<ActionEvent> {

    Partida partida;
    Coordenada coordenada;
    PanelBotones panelBotones;
    // Tablero tablero;
    // Mech mech;

    public MoverMechEventHandler(Partida partida, Coordenada coordenada, PanelBotones panelBotones) {
        this.partida = partida;
        this.coordenada = coordenada;
        this.panelBotones = panelBotones;
        // this.tablero = partida.obtenerTablero();
        // this.mech = mech;
    }

    @Override 
    public void handle(ActionEvent e) {
        partida.moverMechSeleccionado(coordenada);
        panelBotones.habilitarDeshacer();
        partida.notificarTodos();
    }

}