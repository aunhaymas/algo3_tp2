package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Trayectoria;

public class AtaqueLaser extends Ataque{
    public AtaqueLaser(int danio) {
        super(danio);
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return true;
    }

    public void recorrer(Trayectoria trayectoria) {
        for (int i = 0; i <= trayectoria.logitud(); i++) {
            Casilla casillaActual = trayectoria.obtenerCasilla(i);
            casillaActual.recibirAtaque(this);
        }
    }

}
