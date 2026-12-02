package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.unidades.PiezaEdificio;
import edu.fiuba.algo3.modelo.unidades.PiezaMontania;
import edu.fiuba.algo3.modelo.veks.Vek;

public class CosechadorDeBajas implements Seleccionador {

    private Casilla casillaActual;
    private int veksCosechados = 0;
    @Override
    public void seleccionarEdificio(PiezaEdificio edificio) {
        intentarCosecharPieza(edificio);
    }

    @Override
    public void seleccionarMech(Mech mech) {
        intentarCosecharPieza(mech);
    }

    @Override
    public void seleccionarVek(Vek vek) {
        if (vek.estaDestruida()){
            this.veksCosechados++;
            intentarCosecharPieza(vek);
        }
    }

    @Override
    public void seleccionarMontania(PiezaMontania montania) {

    }

    @Override
    public void seleccionarCasilla(Casilla casilla) {
        casillaActual = casilla;
    }
    private void intentarCosecharPieza(Pieza p){
        if (p.estaDestruida()) this.casillaActual.removerPieza();
    }

    public int veksEliminados() {
        return veksCosechados;
    }
}
