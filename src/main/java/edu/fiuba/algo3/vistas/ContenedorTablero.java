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
        mover.setText("Mover");
        setPartida1(mover); // Temporalmente recibe el boton.
        partida.notificarTodos();
        // observable.avanzarPartida(); // Corre la fase vek
        
        ClickEnCanvasEventHandler clickEnCanvasEventHandler = new ClickEnCanvasEventHandler(canvasTablero, partida);
        canvasTablero.setOnMouseClicked(clickEnCanvasEventHandler);

        this.getChildren().setAll(this.canvasTablero, mover);
    }

    public void setPartida1(Button mover) {
        Tablero tablero = this.inicializarTablero1();
        List<Mech> mechs = this.setMechs(tablero);
        redElectrica = new RedElectrica();
        partida = new Partida(tablero, redElectrica, mechs);
        VistaTablero vistaTablero = new VistaTablero(tablero, canvasTablero);
        partida.agregarObserver(vistaTablero);

        // Set the event handler for the "Mover" button
        MoverMechEventHandler botonEntrarEventHandler = new MoverMechEventHandler(partida, mechs.get(0));
        mover.setOnAction(botonEntrarEventHandler);
    }

    public Tablero inicializarTablero1() {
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
        return tablero;
    }

    public List<Mech> setMechs(Tablero tablero) {
        Mech mech1 = new MechDeCombate();
        Coordenada coordenada1 = new Coordenada(3, 4);
        tablero.colocarPieza(mech1, coordenada1);

        return List.of(mech1);
    }

}