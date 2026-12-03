package edu.fiuba.algo3.modelo.partida.fase;

import edu.fiuba.algo3.modelo.Comando;
import edu.fiuba.algo3.modelo.ComandoMover;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class FaseJugador implements FaseTurno {
    private Coordenada coordenadaSeleccionada;
    private Mech mechSeleccionado;
    private ComandoMover comandoMover; // para guardar el movimiento y cancelar
    @Override
    public FaseTurno avanzarFase(Partida p) {
        return new FaseResolucion();
    }

    @Override
    public boolean hayMechSeleccionado() {
        System.out.println("Mech seleccionado: " + this.mechSeleccionado);
        return this.mechSeleccionado != null;
    }

    @Override 
    public boolean mechCoordenadaSeleccionada(Coordenada coordenada) {
        return this.coordenadaSeleccionada != null && this.coordenadaSeleccionada.equals(coordenada);
    }

    @Override
    public void moverMech(Tablero tablero, Coordenada destino){
        this.comandoMover = new ComandoMover(mechSeleccionado,tablero.crearTrayectoria(coordenadaSeleccionada,destino));
        comandoMover.ejecutar();
        this.coordenadaSeleccionada = destino;
    }
    @Override
    public FaseTurno terminarTurno() {
        return new FaseResolucion();
    }
    @Override
    public void seleccionarMech(Mech seleccionado, Coordenada coord) {
        this.coordenadaSeleccionada=coord;
        this.mechSeleccionado = seleccionado;
    }
    @Override
    public void atacar(Tablero tablero, Coordenada destino) {
        this.mechSeleccionado.atacar(tablero,destino);
    }

    @Override
    public void deshacer(Partida p) {
        comandoMover.deshacer(); // mech ya lanza exception si se intenta deshacer 2 veces
    }

}
