package edu.fiuba.algo3.vistas;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.controllers.eventos.ClickEnCanvasEventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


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

        PanelEstadoPartida panelEstado = new PanelEstadoPartida(partida);

        this.canvasTablero = new Canvas(480, 480);
        this.stage = stage;
        this.partida = partida;

        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(25));

        this.canvasTablero = new Canvas(480, 480);
        VistaTablero vistaTablero = new VistaTablero(partida, partida.obtenerTablero(), canvasTablero);
        partida.agregarObserver(vistaTablero);

        this.panelBotones = new PanelBotones(stage, partida);
        ClickEnCanvasEventHandler clickHandler = new ClickEnCanvasEventHandler(canvasTablero, partida, panelBotones);
        canvasTablero.setOnMouseClicked(clickHandler);

        partida.avanzarFase();

        this.getChildren().setAll(this.canvasTablero, panelBotones,panelEstado);
    }

}