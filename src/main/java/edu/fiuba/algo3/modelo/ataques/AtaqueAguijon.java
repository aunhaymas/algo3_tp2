package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Trayectoria;

public class AtaqueAguijon extends Ataque {
    public AtaqueAguijon() {
        super(1);
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return trayectoria.logitud()==1;
    }

    @Override
    public void recorrer(Trayectoria trayectoria) {
        Casilla hit = trayectoria.devolverPrimeraCasillaNoLibre();
        hit.recibirAtaque(this);
    }
}
