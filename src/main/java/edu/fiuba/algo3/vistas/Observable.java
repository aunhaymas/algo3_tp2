package edu.fiuba.algo3.vistas;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.mechs.MechDeCombate;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.veks.Vek;
import edu.fiuba.algo3.vistas.eventos.MoverMechEventHandler;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;

public class Observable {
    // Add an Observer
    // Notify all Observers
    private List<Observer> vistas = new ArrayList<>();
    // El contexto
    private Tablero tablero;
    private List<Mech> mechs = new ArrayList<>();
    private List<Vek> veks = new ArrayList<>();
    private Partida partida;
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
        this.notificarTodos();
    }

    public Tablero obtenerTablero() {
        return tablero;
    }

    public void setPartida() {
        this.partida = new Partida(this.tablero, new RedElectrica(), this.mechs);
        this.notificarTodos();
    }

    public void avanzarPartida() {
        this.partida.avanzarFase();
        this.notificarTodos();
    }

    public void seleccionarMechEn(Coordenada coordenada) {
        partida.seleccionarMechEn(coordenada);
        System.out.println("Mech seleccionado en coordenada: " + coordenada.getX() + ", " + coordenada.getY());
        this.notificarTodos();
    }

    public void colocarMech(Mech mech, Coordenada coordenada) {
        this.tablero.colocarPieza(mech, coordenada);
        this.mechs.add(mech);
        this.notificarTodos();
    }

    public Coordenada obtenerCoordenada(Pieza pieza) {
        return tablero.obtenerCasilla(pieza).getCoordenada();
    }
}
