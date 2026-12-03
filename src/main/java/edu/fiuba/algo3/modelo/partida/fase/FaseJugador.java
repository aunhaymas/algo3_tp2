package edu.fiuba.algo3.modelo.partida.fase;

import edu.fiuba.algo3.modelo.*;
import edu.fiuba.algo3.modelo.excepciones.MovimientoInvalidoException;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.BuscadorBfs;
import edu.fiuba.algo3.modelo.tablero.Tablero;

import java.util.ArrayList;
import java.util.List;

public class FaseJugador implements FaseTurno {
    private Coordenada coordenadaSeleccionada;
    private Mech mechSeleccionado;
    private ComandoMover comandoMover; // para guardar el movimiento y cancelar
    private List<Trayectoria> trayectoriasPosibles = new ArrayList<>();
    private final BuscaTrayectorias buscador = new BuscadorBfs();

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
    public void moverMech(Tablero tablero, Coordenada destino){
        Trayectoria trayectoriaElegida = this.trayectoriasPosibles.stream()
                .filter(t -> t.getCoordenadaDestino().equals(destino))
                .findFirst()
                .orElseThrow(() -> new MovimientoInvalidoException("Coordenada destino inalcanzable"));
        this.comandoMover = new ComandoMover(mechSeleccionado,trayectoriaElegida);
        comandoMover.ejecutar();
        this.coordenadaSeleccionada = destino;
        this.trayectoriasPosibles.clear();
    }
    @Override
    public FaseTurno terminarTurno() {
        return new FaseResolucion();
    }
    @Override
    public void seleccionarMech(Mech seleccionado, Coordenada coord, Tablero tablero) {
        if (seleccionado==null)return;
        this.coordenadaSeleccionada=coord;
        this.mechSeleccionado = seleccionado;
        this.trayectoriasPosibles = this.buscador.trayectoriasDesde(coord, seleccionado, tablero);


    }
    @Override
    public void atacar(Tablero tablero, Coordenada destino) {
        this.mechSeleccionado.atacar(tablero,destino);
    }

    @Override
    public void deshacer(Partida p) {
        comandoMover.deshacer(); // mech ya lanza exception si se intenta deshacer 2 veces
    }
    @Override
    public boolean esperaJugador() {
        return true;
    }
}
