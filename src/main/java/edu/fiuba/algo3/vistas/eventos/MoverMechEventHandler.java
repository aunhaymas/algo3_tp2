package edu.fiuba.algo3.vistas.eventos;

import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.empujes.Norte;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.vistas.Observable;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;


public class MoverMechEventHandler implements EventHandler<ActionEvent> {

    Observable observable;
    Tablero tablero;
    Mech mech;

    public MoverMechEventHandler(Observable observable, Mech mech) {
        this.observable = observable;
        this.tablero = observable.obtenerTablero();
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
            observable.notificarTodos();
        }
    }

}