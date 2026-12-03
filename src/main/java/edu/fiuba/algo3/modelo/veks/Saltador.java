package edu.fiuba.algo3.modelo.veks;

import edu.fiuba.algo3.modelo.unidades.Atacable;
import edu.fiuba.algo3.modelo.ataques.AtaqueMordida;

public class Saltador extends Vek {
    public Saltador(){
        super(2,3);
        this.ataque = new AtaqueMordida();//2 de danio
    }
    
    @Override
    public void atacar(Atacable objetivo) {
        objetivo.recibirAtaque(ataque);
    }

    @Override
    public String nombre() {
        return "Saltador";
    }
}
