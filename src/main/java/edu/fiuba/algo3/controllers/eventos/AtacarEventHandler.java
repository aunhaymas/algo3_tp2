package edu.fiuba.algo3.controllers.eventos;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.excepciones.ObjetoFueraDeRangoException;
import edu.fiuba.algo3.modelo.excepciones.CasillaVaciaException;
import edu.fiuba.algo3.modelo.excepciones.PosicionVaciaException;
import edu.fiuba.algo3.modelo.excepciones.TrayectoriaInvalidaException;
import edu.fiuba.algo3.modelo.excepciones.UnidadSumergidaException;
import edu.fiuba.algo3.modelo.excepciones.UnidadYaAtacoException;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.vistas.PanelBotones;
import edu.fiuba.algo3.vistas.AlertBox;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class AtacarEventHandler implements EventHandler<ActionEvent> {
    private final Partida partida;
    private final Coordenada objetivo;
    private final PanelBotones panelBotones;

    public AtacarEventHandler(Partida partida, Coordenada objetivo, PanelBotones panelBotones) {
        this.partida = partida;
        this.objetivo = objetivo;
        this.panelBotones = panelBotones;
    }

    @Override
    public void handle(ActionEvent e) {
        try {
            this.partida.atacar(this.objetivo);
            this.panelBotones.deshabilitarBotonAtacar();
            this.panelBotones.deshabilitarBotonMover();
        } catch (ObjetoFueraDeRangoException | CasillaVaciaException | PosicionVaciaException | TrayectoriaInvalidaException | UnidadSumergidaException | UnidadYaAtacoException ex) {
            AlertBox.display(ex.getMessage());
        }
    }
}