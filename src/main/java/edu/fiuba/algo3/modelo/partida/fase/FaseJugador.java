package edu.fiuba.algo3.modelo.partida.fase;

import edu.fiuba.algo3.modelo.*;
import edu.fiuba.algo3.modelo.excepciones.MovimientoInvalidoException;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.BuscadorBfs;
import edu.fiuba.algo3.modelo.tablero.Tablero;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FaseJugador implements FaseTurno {
    private Coordenada coordenadaSeleccionada;
    private Mech mechSeleccionado;
    private List<Trayectoria> trayectoriasPosibles = new ArrayList<>();
    private final BuscaTrayectorias buscador = new BuscadorBfs();
    private final Map<Mech, ComandoMover> movimientosDelTurno = new HashMap<>();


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
        Trayectoria trayectoriaElegida = this.trayectoriasPosibles.stream()
                .filter(t -> t.getCoordenadaDestino().equals(destino))
                .findFirst()
                .orElseThrow(() -> new MovimientoInvalidoException("Coordenada destino inalcanzable"));
        ComandoMover comandoMover = new ComandoMover(mechSeleccionado,trayectoriaElegida);
        comandoMover.ejecutar();
        this.movimientosDelTurno.put(mechSeleccionado, comandoMover);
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
        ComandoMover comando = this.movimientosDelTurno.get(this.mechSeleccionado);
        comando.deshacer(); // mech ya lanza exception si se intenta deshacer 2 veces
    }
    @Override
    public boolean esperaJugador() {
        return true;
    }

    @Override
    public boolean puedeDeshacerMovimiento() {
        return this.mechSeleccionado != null
                && this.movimientosDelTurno.containsKey(this.mechSeleccionado)
                && this.mechSeleccionado.puedeDeshacerMovimiento();
    }

}
