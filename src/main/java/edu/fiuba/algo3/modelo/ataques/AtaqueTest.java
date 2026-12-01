package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Trayectoria;

public class AtaqueTest extends Ataque{
    public AtaqueTest(int danio) {
        super(danio);
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return true;
    }
}
