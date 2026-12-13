package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.Casilla;

public class Terrestre implements TipoMovimiento{
    @Override
    public boolean puedeTransitar(Casilla casilla) {
        return casilla.estaLibre();
    }

    @Override
    public boolean puedeTerminarEn(Casilla casilla) {
        return casilla.puedeTerminarAca(this);
    }

    @Override
    public boolean puedeTerminarEnAcido() {
        return true;
    }

    @Override
    public boolean puedeTerminarEnAgua() {
        return true;
    }

    @Override
    public void sobreAgua(Unidad unidad) {
        unidad.sumergir();
    }

    @Override
    public void sobreAcido(Unidad unidad) {
        unidad.contaminar();
        unidad.salirDelAgua();
    }

    @Override
    public void sobreSuelo(Unidad unidad) {
        unidad.salirDelAgua();
    }
}
