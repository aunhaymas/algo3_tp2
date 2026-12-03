package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.eventos.AtacarEventHandler;
import edu.fiuba.algo3.controllers.eventos.TerminarTurnoEventHandler;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.Observer;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.controllers.eventos.DeshacerMovimientoEventHandler;
import edu.fiuba.algo3.controllers.eventos.MoverMechEventHandler;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class PanelBotones extends HBox implements Observer {
    Button mover;
    Button atacar;
    Button deshacer;
    Button terminarTurno;
    Stage stage;
    Partida partida;

    public PanelBotones(Stage stage, Partida partida) {
        super();
        this.stage = stage;
        this.partida = partida;
        this.setSpacing(10);
        this.setAlignment(Pos.CENTER);
    
        mover = new Button("Mover");
        mover.setDisable(true);
        atacar = new Button("Atacar");
        atacar.setDisable(true);
        deshacer = new Button("Deshacer");
        deshacer.setDisable(true);
        deshacer.setOnAction(new DeshacerMovimientoEventHandler(partida));
        terminarTurno = new Button("Terminar Turno");
        terminarTurno.setOnAction(new TerminarTurnoEventHandler(partida));
        this.getChildren().addAll(mover, atacar, deshacer,terminarTurno);
        partida.agregarObserver(this);
    }

    public void habilitarBotonMover(Coordenada coordenada) {
        System.out.println("Habilitando boton mover a coordenada: " + coordenada);
        mover.setDisable(false);
        MoverMechEventHandler moverMechEventHandler = new MoverMechEventHandler(partida,coordenada,this);
        mover.setOnAction(moverMechEventHandler);
    }

    public void deshabilitarBotonMover() {
        mover.setDisable(true);
    }


    @Override
    public void update(Observable observable) {
        deshacer.setDisable(!this.partida.puedeDeshacerMovimiento());
        terminarTurno.setDisable(this.partida.esGameOver());

        if (!this.partida.hayMechSeleccionado() || this.partida.esGameOver()) {
            mover.setDisable(true);
            atacar.setDisable(true);
        }
    }

    public void habilitarBotonAtacar(Coordenada coordenada) {
        atacar.setDisable(false);
        atacar.setOnAction(new AtacarEventHandler(partida, coordenada, this));
    }

    public void deshabilitarBotonAtacar() {
        atacar.setDisable(true);
    }
}
