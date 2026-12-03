package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeNulo;

public class PiezaMontania implements Pieza{
    @Override
    public void entrarEn(Casilla casilla) {

    }

    @Override
    public Empuje recibirAtaqueConEmpuje(Ataque ataque) {
        return new EmpujeNulo();
    }

    @Override
    public void recibirAtaque(Ataque ataque) {

    }

    @Override
    public boolean estaDestruida() {
        return false;
    }

    @Override
    public int getVida() {
        return 1;
    }

    @Override
    public void notificarEmpuje(Coordenada direccion) {

    }

    @Override
    public void serSeleccionadoPor(Seleccionador seleccionador) {
        seleccionador.seleccionarMontania(this);
    }
    @Override
    public void serEmpujada(Casilla origen, Casilla destino) {}
}
