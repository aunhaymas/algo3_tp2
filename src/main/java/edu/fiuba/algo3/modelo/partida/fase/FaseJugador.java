package edu.fiuba.algo3.modelo.partida.fase;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class FaseJugador implements FaseTurno {
    private Coordenada coordenadaSeleccionada;
    private Mech mechSeleccionado;
    @Override
    public FaseTurno avanzarFase(Partida p) {
        return new FaseResolucion();
    }

    @Override
    public void moverMech(Tablero tablero, Coordenada destino){
        tablero.moverPieza(this.coordenadaSeleccionada,destino);
        this.coordenadaSeleccionada = destino;
    }
    @Override
    public FaseTurno terminarTurno(Partida p) {
        return new FaseResolucion();
    }
    @Override
    public void seleccionarMech(Mech seleccionado, Coordenada coord) {
        this.mechSeleccionado = seleccionado;
        this.coordenadaSeleccionada=coord;
    }
    @Override
    public void atacar(Tablero tablero, Coordenada destino) {

        this.mechSeleccionado.atacar(tablero,destino);
    }

}
