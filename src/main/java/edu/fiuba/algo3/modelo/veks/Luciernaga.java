package edu.fiuba.algo3.modelo.veks;

import edu.fiuba.algo3.modelo.ataques.*;
import edu.fiuba.algo3.modelo.unidades.Atacable;

public class Luciernaga extends Vek {
    public Luciernaga(){
        super(3,2);
        this.ataque = new AtaqueAcido();
    }

    @Override
    public void atacar(Atacable objetivo) {
        objetivo.recibirAtaque(ataque);
    }
    @Override
    public String nombre() {
        return "Luciernaga";
    }
}
