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


public class MoverMechEventHandler implements EventHandler<ActionEvent> {

    Partida partida;
    Tablero tablero;
    Mech mech;

    public MoverMechEventHandler(Partida partida, Mech mech) {
        this.partida = partida;
        this.tablero = partida.obtenerTablero();
        this.mech = mech;
    }

    @Override 
    public void handle(ActionEvent e) {
        if (mech == null) {
            System.out.println("This has no mech.");
        } else {
            Casilla casilla_origen = tablero.obtenerCasilla(mech);
            Casilla casilla_destino = casilla_origen.casillaAdyacente(new Norte());
            List<Casilla> camino = List.of(casilla_origen, casilla_destino);
            Trayectoria trayectoria = new Trayectoria(camino);
            mech.moverseA(trayectoria);
            partida.notificarTodos();
        }
    }

}