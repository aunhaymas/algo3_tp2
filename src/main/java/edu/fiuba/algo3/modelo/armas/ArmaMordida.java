package edu.fiuba.algo3.modelo.armas;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.ataques.AtaqueAcido;
import edu.fiuba.algo3.modelo.ataques.AtaqueMordida;
import edu.fiuba.algo3.modelo.unidades.Atacable;


public class ArmaMordida extends Arma{

    @Override
    public void recorrer(Trayectoria trayectoria) {
        Casilla hit = trayectoria.devolverPrimeraCasillaNoLibre();
        hit.recibirAtaque(new AtaqueMordida());
    }

    @Override
    public void atacar(Atacable objetivo) {
        objetivo.recibirAtaque(new AtaqueMordida());
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return trayectoria.logitud()==1;
    }
}
