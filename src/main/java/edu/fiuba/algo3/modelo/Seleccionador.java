package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.EdificioNuevo;
import edu.fiuba.algo3.modelo.unidades.PiezaEdificio;
import edu.fiuba.algo3.modelo.unidades.PiezaMontania;
import edu.fiuba.algo3.modelo.veks.Vek;

public interface Seleccionador {
    default void seleccionarEdificio(PiezaEdificio edificio) {}

    default void seleccionarMech(Mech mech) {}

    default void seleccionarVek(Vek vek) {}

    default void seleccionarMontania(PiezaMontania montania) {}

    default void seleccionarCasilla(Casilla casilla) {}

    default void seleccionarEdificioNuevo(EdificioNuevo edificio) {}
}