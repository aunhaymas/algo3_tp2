package edu.fiuba.algo3.modelo.empujes;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public interface Empuje {
    void empujar(Casilla casilla);

    Empuje prepararDesde(Coordenada origen);
}
