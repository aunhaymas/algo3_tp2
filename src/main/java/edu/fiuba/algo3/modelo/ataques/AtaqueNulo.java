package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Trayectoria;

public class AtaqueNulo extends Ataque {
    
    public AtaqueNulo() {
        super(0);
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return false;
    }

    @Override
    public void recorrer(Trayectoria trayectoria) {}
}
