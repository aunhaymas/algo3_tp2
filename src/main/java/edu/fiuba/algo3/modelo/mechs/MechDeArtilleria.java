package edu.fiuba.algo3.modelo.mechs;

import edu.fiuba.algo3.modelo.ataques.AtaqueArtilleria;

public class MechDeArtilleria extends Mech {
    public MechDeArtilleria() {
        this.vida = 2;
        this.ataque = new AtaqueArtilleria();
    }
    @Override
    public String nombre() {
        return "M.Artillero";
    }
}
