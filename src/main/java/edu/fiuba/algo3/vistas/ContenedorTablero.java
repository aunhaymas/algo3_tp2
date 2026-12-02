package edu.fiuba.algo3.vistas;

import java.util.List;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.mechs.MechDeArtilleria;
import edu.fiuba.algo3.modelo.mechs.MechDeCanon;
import edu.fiuba.algo3.modelo.mechs.MechDeCombate;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.modelo.unidades.PiezaEdificio;
import edu.fiuba.algo3.modelo.veks.Saltador;
import edu.fiuba.algo3.modelo.veks.Avispon;
import edu.fiuba.algo3.modelo.veks.Luciernaga;
import edu.fiuba.algo3.modelo.veks.Vek;
import edu.fiuba.algo3.vistas.eventos.ClickEnCanvasEventHandler;
import edu.fiuba.algo3.vistas.eventos.MoverMechEventHandler;
import edu.fiuba.algo3.vistas.eventos.AvanzarFaseEventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class ContenedorTablero extends VBox {

    private Canvas canvasTablero;
    private Partida partida;
    private RedElectrica redElectrica;
    Stage stage;

    public ContenedorTablero(Stage stage) {
        super();
        // this.tablero = tablero;
        this.stage = stage;

        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(25));

        this.canvasTablero = new Canvas(540, 540);
        Button mover = new Button();
        mover.setText("Avanzar Fase");
        setPartida2(mover); // Temporalmente recibe el boton.
        partida.notificarTodos();
        // observable.avanzarPartida(); // Corre la fase vek
        
        ClickEnCanvasEventHandler clickEnCanvasEventHandler = new ClickEnCanvasEventHandler(canvasTablero, partida);
        canvasTablero.setOnMouseClicked(clickEnCanvasEventHandler);

        this.getChildren().setAll(this.canvasTablero, mover);
    }

    public void setPartida1(Button mover) {
        Tablero tablero = this.inicializarTablero(List.of(
                "AAAASSSS",
                "AAAASSSS",
                "AASSSÁSS",
                "AASSSSSS",
                "SSESESES",
                "SSSSSSSS",
                "SSESESES",
                "MMMMMMMM"
        ));
        List<Mech> mechs = this.setMechs(tablero);
        redElectrica = new RedElectrica();
        partida = new Partida(tablero, redElectrica, mechs);
        VistaTablero vistaTablero = new VistaTablero(tablero, canvasTablero);
        partida.agregarObserver(vistaTablero);

        // Set the event handler for the "Mover" button
        MoverMechEventHandler botonEntrarEventHandler = new MoverMechEventHandler(partida, mechs.get(0));
        mover.setOnAction(botonEntrarEventHandler);
    }

    public Tablero inicializarTablero(List<String> lineas) {
        ParserTablero parserTablero = new ParserTablero(new TerrenosFactory());
        return parserTablero.parsear(lineas);
    }

    public List<Mech> setMechs(Tablero tablero) {
        Mech mech1 = new MechDeCombate();
        Coordenada coordenada1 = new Coordenada(3, 4);
        tablero.colocarPieza(mech1, coordenada1);

        return List.of(mech1);
    }

    public void setPartida2(Button avanzar) {
        Tablero tablero = this.inicializarTablero(List.of(
                "SSMMMMSS",
                "SSSSSSSS",
                "SSESSESS",
                "SSSSSSSS",
                "SSESSESS",
                "SMSMSSMS",
                "SÁESSEÁS",
                "SÁMMMMÁS"
        ));
        List<Vek> veks = this.setVeks(tablero);
        redElectrica = new RedElectrica();
        partida = new Partida(tablero, redElectrica, List.of());
        VistaTablero vistaTablero = new VistaTablero(tablero, canvasTablero);
        partida.agregarObserver(vistaTablero);

        // Set the event handler for the "Mover" button
        AvanzarFaseEventHandler botonEntrarEventHandler = new AvanzarFaseEventHandler(partida);
        avanzar.setOnAction(botonEntrarEventHandler);
    }

    public List<Vek> setVeks(Tablero tablero) {
        Vek vek1 = new Saltador();
        Coordenada coordenada1 = new Coordenada(3, 4);
        //tablero.solicitarEmergenciaEn(coordenada1, vek1);

        Vek vek2 = new Avispon();
        Coordenada coordenada2 = new Coordenada(3, 1);
        //tablero.solicitarEmergenciaEn(coordenada2, vek2);

        Vek vek3 = new Luciernaga();
        Coordenada coordenada3 = new Coordenada(4, 3);
        tablero.solicitarEmergenciaEn(coordenada3, vek3);
        tablero.colocarPieza(new PiezaEdificio(new RedElectrica()),new Coordenada(2,6));
        tablero.colocarPieza(new PiezaEdificio(new RedElectrica()),new Coordenada(3,6));
        tablero.colocarPieza(new PiezaEdificio(new RedElectrica()),new Coordenada(0,6));
        return List.of(vek1, vek2, vek3);
    }

}