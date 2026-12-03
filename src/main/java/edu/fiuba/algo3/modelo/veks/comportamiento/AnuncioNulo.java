package edu.fiuba.algo3.modelo.veks.comportamiento;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class AnuncioNulo implements AnuncioDeAtaque {
    @Override
    public void ejecutarAtaque(Tablero contexto) {

    }

    @Override
    public void desplazarAtaque(Coordenada cambio) {

    }

    @Override
    public boolean esObjetivo(Coordenada coordenada) {
        return false;
    }
}
