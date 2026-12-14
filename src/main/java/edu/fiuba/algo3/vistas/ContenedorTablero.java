package edu.fiuba.algo3.vistas;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.controllers.eventos.ClickEnCanvasEventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.net.URL;


public class ContenedorTablero extends VBox {

    private Canvas canvasTablero;
    private PanelBotones panelBotones;
    private Partida partida;
    private RedElectrica redElectrica;
    Stage stage;

    public ContenedorTablero(Stage stage, Partida partida) {
        super();
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(25));
        this.setSpacing(15);
        this.configurarFondo();

        PanelEstadoPartida panelEstado = new PanelEstadoPartida(partida);

        this.canvasTablero = new Canvas(480, 480);
        this.stage = stage;
        this.partida = partida;

        //this.setAlignment(Pos.CENTER);
        //this.setPadding(new Insets(25));

        //this.canvasTablero = new Canvas(480, 480);
        VistaTablero vistaTablero = new VistaTablero(partida, partida.obtenerTablero(), canvasTablero);
        partida.agregarObserver(vistaTablero);

        this.panelBotones = new PanelBotones(stage, partida);
        ClickEnCanvasEventHandler clickHandler = new ClickEnCanvasEventHandler(canvasTablero, partida, panelBotones);
        canvasTablero.setOnMouseClicked(clickHandler);

        partida.avanzarFase();

        PanelDeReferencias panelDeReferencias = new PanelDeReferencias();
        this.imprimirEstadoDelJuegoConPanelDeReferencias(panelEstado, panelDeReferencias);

        //this.getChildren().setAll(this.canvasTablero, panelBotones,panelEstado);
    }

    private void imprimirEstadoDelJuegoConPanelDeReferencias(PanelEstadoPartida panelEstado, PanelDeReferencias panelReferencias) {
        VBox columnaJuego = new VBox(15, this.canvasTablero, panelBotones, panelEstado);
        columnaJuego.setAlignment(Pos.CENTER);

        HBox filaPrincipal = new HBox(25, columnaJuego, panelReferencias);
        filaPrincipal.setAlignment(Pos.CENTER);

        this.getChildren().setAll(filaPrincipal);
    }

    private void configurarFondo() {
        URL recurso = getClass().getResource("/fondo.jpg");

        if (recurso != null) {
            Image imagen = new Image(recurso.toExternalForm());
            BackgroundSize tamano = new BackgroundSize(100, 100, true, true, true, true);
            BackgroundImage fondo = new BackgroundImage(
                    imagen,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    tamano
            );
            this.setBackground(new Background(fondo));
        } else {
            this.setStyle("-fx-background-color: linear-gradient(to bottom, #1b263b, #0d1b2a);");
        }
    }
}