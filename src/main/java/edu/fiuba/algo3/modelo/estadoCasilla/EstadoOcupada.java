package edu.fiuba.algo3.modelo.estadoCasilla;

import edu.fiuba.algo3.modelo.*;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.ataques.DanioColision;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeNulo;
import edu.fiuba.algo3.modelo.excepciones.PosicionOcupadaException;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.veks.Vek;

public class EstadoOcupada implements EstadoCasilla{
    private final Pieza pieza;

    public EstadoOcupada(Pieza pieza) {
        this.pieza = pieza;
    }

    @Override
    public EstadoCasilla recibirEmpuje(Casilla origen, Casilla destino, Pieza pieza) {
        destino.recibirAtaque(new DanioColision());
        origen.recibirAtaque(new DanioColision());
        return this;
    }

    @Override
    public boolean estaLibre() {
        return false;
    }

    @Override
    public Empuje recibirAtaque(Ataque ataque) {
        return pieza.recibirAtaqueConEmpuje(ataque);
    }

    @Override
    public Pieza obtenerPieza() {
        return this.pieza;
    }

    @Override
    public boolean tienePieza(Pieza pieza) {
        return this.pieza.equals(pieza);
    }

    @Override
    public void empujarA(Casilla origen, Casilla destino) {
        this.pieza.serEmpujada(origen, destino);
    }

    @Override
    public EstadoCasilla emergencia(Vek vek){
        return new EstadoEmergenciaFallida(this.pieza,vek);
    }

    @Override
    public EstadoCasilla recibirPieza(Pieza pieza, Casilla casilla) {
        Coordenada coord = casilla.getCoordenada();
        throw new PosicionOcupadaException(coord.getX(),coord.getY());
    }

    @Override
    public EstadoCasilla resolverEmergenciaIniciarTurno(){
        return this;
    }

    @Override
    public void serSeleccionadoPor(Seleccionador seleccionador) {
        this.pieza.serSeleccionadoPor(seleccionador);
    }
}
