package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.Observer;
import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

public class PanelEstadoPartida extends HBox implements Observer {
    private final Partida partida;
    private final Label labelTurno;
    private final Label labelRed;

    public PanelEstadoPartida(Partida partida) {
        this.partida = partida;
        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);

        this.labelTurno = new Label();
        this.labelRed = new Label();

        labelRed.setTextFill(Color.WHITE);
        labelTurno.setTextFill(Color.WHITE);

        this.getChildren().addAll(labelTurno, labelRed);

        actualizar();
        this.partida.agregarObserver(this);
    }

    @Override
    public void update(Observable observable) {
        actualizar();
    }

    private void actualizar() {
        labelTurno.setText("Turno: " + partida.turnoActual() + " / 5");
        labelRed.setText("Red Electrica: " + partida.energiaRedActual());
    }
}