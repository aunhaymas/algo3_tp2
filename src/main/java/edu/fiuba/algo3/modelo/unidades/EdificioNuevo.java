package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeNulo;

public class EdificioNuevo implements Pieza {
    private final RedElectrica red;
    private int vida = 2;
    public EdificioNuevo(RedElectrica redElectrica) {
        this.red=redElectrica;
    }

    @Override
    public void entrarEn(Casilla casilla) {
        
    }

    @Override
    public Empuje recibirAtaqueConEmpuje(Ataque ataque) {
        if (vida > 0) {
            this.red.edificioDestruido();
            this.vida--; //
        }
        return new EmpujeNulo();
    }

    @Override
    public void recibirAtaque(Ataque ataque) {
        this.recibirAtaqueConEmpuje(ataque);
    }

    @Override
    public boolean estaDestruida() {
        return false;
    }

    @Override
    public int getVida() {
        return this.vida;
    }

    @Override
    public void notificarEmpuje(Coordenada direccion) {

    }

    @Override
    public void serSeleccionadoPor(Seleccionador seleccionador) {
        seleccionador.seleccionarEdificioNuevo(this);
    }
    @Override
    public void serEmpujada(Casilla origen, Casilla destino) {}
}
