package edu.fiuba.algo3.modelo.mechs;

import edu.fiuba.algo3.modelo.ataques.AtaqueCanon;

public class MechDeCanon extends Mech {
    public MechDeCanon() {
        this.vida = 3;
        this.ataque = new AtaqueCanon();//1 de danio
    }
    @Override
    public String nombre() {
        return "M.Canon";
    }
}
