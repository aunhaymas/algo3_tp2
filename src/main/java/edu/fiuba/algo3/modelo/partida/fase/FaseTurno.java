package edu.fiuba.algo3.modelo.partida.fase;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public interface FaseTurno {
    FaseTurno avanzarFase(Partida p);
    default boolean hayMechSeleccionado() { return false; }
    default boolean mechCoordenadaSeleccionada(Coordenada coordenada) { return false; }
    default void seleccionarMech(Mech seleccionado, Coordenada coord, Tablero tablero) {}
    default void moverMech(Tablero tablero, Coordenada destino) {}
    default void atacar(Tablero tablero, Coordenada destino) {}
    default void deshacer(Partida p) {}
    default FaseTurno terminarTurno() {
        return this;
    }
    default boolean esperaJugador() {
        return false;
    }

    default boolean puedeDeshacerMovimiento(){return false;}
}
