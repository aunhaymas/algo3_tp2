package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.Casilla;

public interface TipoMovimiento {
    public boolean puedeTransitar(Casilla casilla);
    public boolean puedeTerminarEn(Casilla casilla);

    boolean puedeTerminarEnAcido();

    boolean puedeTerminarEnAgua();

    default void sobreAgua(Unidad unidad) {}
    default void sobreAcido(Unidad unidad) {}
    default void sobreSuelo(Unidad unidad) {}
}
