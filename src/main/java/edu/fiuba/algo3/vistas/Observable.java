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

    public void inicializarTablero(Canvas canvasTablero) {
        ParserTablero parserTablero = new ParserTablero(new TerrenosFactory());
        this.tablero = parserTablero.parsear(List.of(
                "AAAASSSS",
                "AAAASSSS",
                "AASSSÁSS",
                "AASSSSSS",
                "SSESESES",
                "SSSSSSSS",
                "SSESESES",
                "MMMMMMMM"
        ));
        VistaTablero vistaTablero = new VistaTablero(tablero, canvasTablero);
        this.agregarObserver(vistaTablero);
        for (Casilla casilla: tablero.iterarCasillas()) {
            VistaCasilla vistaCasilla = new VistaCasilla(casilla, canvasTablero);
            this.agregarObserver(vistaCasilla);
        }
    }

    public Tablero obtenerTablero() {
        return tablero;
    }

    public void setMechs(Canvas canvasTablero, Button mover) {
        Mech mech1 = new MechDeCombate();
        Coordenada coordenada1 = new Coordenada(3, 4);
        this.colocarMech(mech1, coordenada1);
        VistaPieza vistaPieza = new VistaPieza(mech1, coordenada1, canvasTablero);
        this.agregarObserver(vistaPieza);

        // Set the event handler for the "Mover" button
        // MoverMechEventHandler botonEntrarEventHandler = new MoverMechEventHandler(this, mech1);
        // mover.setOnAction(botonEntrarEventHandler);
        // this.notificarTodos();

        // Mech mech2 = new MechDeCanon();
        // tablero.colocarPieza(mech2, new Coordenada(5, 4));
        // Mech mech3 = new MechDeArtilleria();
        // tablero.colocarPieza(mech3, new Coordenada(7, 3));
    }

    public void setPartida() {
        this.partida = new Partida(this.tablero, new RedElectrica(), this.mechs);
    }

    public void avanzarPartida() {
        this.partida.avanzarFase();
    }

    public void seleccionarMechEn(Coordenada coordenada) {
        partida.seleccionarMechEn(coordenada);
        System.out.println("Mech seleccionado en coordenada: " + coordenada.getX() + ", " + coordenada.getY());
    }

    public void colocarMech(Mech mech, Coordenada coordenada) {
        this.tablero.colocarPieza(mech, coordenada);
        this.mechs.add(mech);
    }

    public Coordenada obtenerCoordenada(Pieza pieza) {
        return tablero.obtenerCasilla(pieza).getCoordenada();
    }
}
