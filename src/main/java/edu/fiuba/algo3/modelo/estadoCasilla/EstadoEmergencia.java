package edu.fiuba.algo3.modelo.estadoCasilla;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeNulo;
import edu.fiuba.algo3.modelo.excepciones.CasillaVaciaException;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.veks.Vek;

public class EstadoEmergencia implements EstadoCasilla{
    private Pieza ocupante = null;
    private final Pieza vekEnterrado;

    public EstadoEmergencia(Pieza vekEnterrado) {
        this.vekEnterrado = vekEnterrado;
    }

    @Override
    public EstadoCasilla recibirEmpuje(Casilla origen, Casilla destino, Pieza pieza) {
        origen.moverContenidoA(destino);
        pieza.notificarEmpuje(origen.direccionA(destino));
        return new EstadoEmergenciaFallida(pieza,vekEnterrado);
    }

    @Override
    public boolean estaLibre() {
        return true;
    }

    @Override
    public Empuje recibirAtaque(Ataque ataque) {
        return new EmpujeNulo();
    }

    @Override
    public Pieza obtenerPieza() {
        throw new CasillaVaciaException("La casilla esta Vacia");
    }

    @Override
    public boolean tienePieza(Pieza pieza) {
        return false;
    }

    @Override
    public void empujarA(Casilla origen, Casilla destino) {
        //no hay pieza
    }

    @Override
    public EstadoCasilla emergencia(Vek vek) {
        return this;
    }

    @Override
    public EstadoCasilla recibirPieza(Pieza pieza,Casilla casilla) {
        return new EstadoEmergenciaFallida(pieza,vekEnterrado);
    }

    @Override
    public EstadoCasilla resolverEmergenciaIniciarTurno() {
        return new EstadoOcupada(this.vekEnterrado);
    }

    @Override
    public void serSeleccionadoPor(Seleccionador seleccionador) {

    }


    @Override
    public EstadoCasilla limpiarCasilla() {
        return this;
    }
}
