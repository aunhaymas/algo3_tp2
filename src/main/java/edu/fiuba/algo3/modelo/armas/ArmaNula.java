package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.unidades.Atacable;


public class ArmaNula extends Arma {
    @Override
    public void atacar(Atacable objetivo) {

    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return false;
    }

    @Override
    public void recorrer(Trayectoria trayectoria) {

    }
}
