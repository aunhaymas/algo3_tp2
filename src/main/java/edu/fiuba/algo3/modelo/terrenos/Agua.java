package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.unidades.TipoMovimiento;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Agua implements TipoTerreno{

    @Override
    public void aplicarEfecto(Unidad unidad){
        unidad.aplicarEfectoAgua();
    }

    @Override
    public boolean esTransitable() { 
        return true; 
    }

    public boolean puedeTerminarAca(TipoMovimiento mov) {
        return mov.puedeTerminarEnAgua();
    }
}
