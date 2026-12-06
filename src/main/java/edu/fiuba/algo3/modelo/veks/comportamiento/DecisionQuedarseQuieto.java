package edu.fiuba.algo3.modelo.veks.comportamiento;

import edu.fiuba.algo3.modelo.veks.Decision;

public class DecisionQuedarseQuieto implements Decision {
    @Override
    public AnuncioDeAtaque ejecutar() {
        return new AnuncioNulo();
    }
}
