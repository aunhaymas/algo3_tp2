package edu.fiuba.algo3.modelo.veks;

import edu.fiuba.algo3.modelo.ataques.*;
import edu.fiuba.algo3.modelo.unidades.Atacable;
import edu.fiuba.algo3.modelo.unidades.Volador;

public class Avispon extends Vek {
    public Avispon(){
        super(2,4);
        this.ataque = new AtaqueAguijon();
        this.tipoMovimiento = new Volador();
    }
    
    @Override
    public void atacar(Atacable objetivo) {
        objetivo.recibirAtaque(ataque);
    }

     @Override
    public void sumergir() {
        // Se sobrescribe vacío para que no reciba daño ni cambie de estado
    }

    @Override
    public void contaminar(){
        //al ser volador el acido no lo contamina
    }
    @Override
    public String nombre() {
        return "Avispon";
    }
    
}
