package edu.fiuba.algo3.vistas;

import java.util.List;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.mechs.MechDeArtilleria;
import edu.fiuba.algo3.modelo.mechs.MechDeCanon;
import edu.fiuba.algo3.modelo.mechs.MechDeCombate;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.vistas.eventos.ClickEnCanvasEventHandler;
import edu.fiuba.algo3.vistas.eventos.MoverMechEventHandler;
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
    private Observable observable;
    Stage stage;

    public ContenedorTablero(Stage stage) {
        super();
        // this.tablero = tablero;
        this.stage = stage;
        this.observable = new Observable();

        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(25));

        this.canvasTablero = new Canvas(540, 540);
        Button mover = new Button();
        mover.setText("Mover");
        Tablero tablero = this.inicializarTablero();
        setMechs(canvasTablero, mover);
        observable.setPartida();
        // observable.avanzarPartida(); // Corre la fase vek
        
        ClickEnCanvasEventHandler clickEnCanvasEventHandler = new ClickEnCanvasEventHandler(canvasTablero, observable);
        canvasTablero.setOnMouseClicked(clickEnCanvasEventHandler);

        this.getChildren().setAll(this.canvasTablero, mover);
    }

    public Tablero inicializarTablero() {
        ParserTablero parserTablero = new ParserTablero(new TerrenosFactory());
        Tablero tablero = parserTablero.parsear(List.of(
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
        observable.setTablero(tablero);
        observable.agregarObserver(vistaTablero);
        return tablero;
    }

    public void setMechs(Canvas canvasTablero, Button mover) {
        Mech mech1 = new MechDeCombate();
        Coordenada coordenada1 = new Coordenada(3, 4);
        observable.colocarMech(mech1, coordenada1);
        // VistaPieza vistaPieza = new VistaPieza(mech1, coordenada1, canvasTablero);
        // this.agregarObserver(vistaPieza);

        // Set the event handler for the "Mover" button
        MoverMechEventHandler botonEntrarEventHandler = new MoverMechEventHandler(observable, mech1);
        mover.setOnAction(botonEntrarEventHandler);

        // Mech mech2 = new MechDeCanon();
        // tablero.colocarPieza(mech2, new Coordenada(5, 4));
        // Mech mech3 = new MechDeArtilleria();
        // tablero.colocarPieza(mech3, new Coordenada(7, 3));
        observable.notificarTodos();
    }

}