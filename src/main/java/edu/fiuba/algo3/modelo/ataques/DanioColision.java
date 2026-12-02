package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Trayectoria;

public class DanioColision extends Ataque{
    public DanioColision() {
        super(1);
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return true;
    }
}
