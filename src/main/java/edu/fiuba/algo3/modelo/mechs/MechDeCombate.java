package edu.fiuba.algo3.modelo.mechs;

import edu.fiuba.algo3.modelo.ataques.AtaquePunio;

public class MechDeCombate extends Mech {
    public MechDeCombate() {
        this.vida = 3;
        this.ataque = new AtaquePunio();//2 de danio
    }
    @Override
    public String nombre() {
        return "M.Combate";
    }
}
