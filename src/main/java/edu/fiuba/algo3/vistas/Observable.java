package edu.fiuba.algo3.vistas;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.veks.Vek;

public class Observable {
    // Add an Observer
    // Notify all Observers
    private List<Observer> vistas = new ArrayList<>();
    // El contexto
    private Tablero tablero;
    private List<Mech> mechs = new ArrayList<>();
    private List<Vek> veks = new ArrayList<>();
    private Mech selectedMech;


    public void agregarObserver(Observer o) {
        vistas.add(o);
    }

    public void notificarTodos() {
        for (Observer vista : vistas) {
            vista.update(this);
        }
    }

    public void setTablero(Tablero tablero) {
        this.tablero = tablero;
    }

    public Tablero obtenerTablero() {
        return tablero;
    }

    public void colocarMech(Mech mech, Coordenada coordenada) {
        this.tablero.colocarPieza(mech, coordenada);
        this.mechs.add(mech);
    }

    public Coordenada obtenerCoordenada(Pieza pieza) {
        return tablero.obtenerCasilla(pieza).getCoordenada();
    }
}
