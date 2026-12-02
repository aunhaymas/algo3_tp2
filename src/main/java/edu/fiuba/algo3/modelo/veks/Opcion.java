package edu.fiuba.algo3.modelo.veks;

import edu.fiuba.algo3.modelo.veks.comportamiento.AnuncioDeAtaque;
import edu.fiuba.algo3.modelo.veks.comportamiento.AnuncioNulo;
import edu.fiuba.algo3.modelo.veks.comportamiento.Evaluador;
import edu.fiuba.algo3.modelo.veks.comportamiento.OpcionAcercarseAEdificio;

public interface Opcion {
    void evaluarse(Evaluador evaluador);
    AnuncioDeAtaque ejecutar(Vek vek);
}
