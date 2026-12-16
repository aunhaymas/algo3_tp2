package edu.fiuba.algo3.modelo.estadoCasilla;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.ataques.DanioColision;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeNulo;
import edu.fiuba.algo3.modelo.excepciones.PosicionOcupadaException;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.veks.Vek;

public class EstadoEmergenciaFallida implements EstadoCasilla {
    private final Pieza pieza;
    private final Pieza vekEnterrado;

    public EstadoEmergenciaFallida(Pieza pieza, Pieza vekEnterrado) {
        this.pieza = pieza;
        this.vekEnterrado = vekEnterrado;
    }

    @Override
    public EstadoCasilla recibirEmpuje(Casilla origen, Casilla destino, Pieza pieza) {
        //no hace nada aunque estaría bueno ver si hay un caso donde empujen otra pieza a esta casilla
        //donde ya hay otra pieza.

        //mmmh, creo que no deberia pasar
        return this;
    }

    @Override
    public boolean estaLibre() {
        return false;
    }

    @Override
    public Empuje recibirAtaque(Ataque ataque) {
        return this.pieza.recibirAtaqueConEmpuje(ataque);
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
        destino.recibirEmpuje(origen,this.pieza);
    }

    @Override
    public EstadoCasilla emergencia(Vek vek) {
        return this;
    }

    @Override
    public EstadoCasilla recibirPieza(Pieza pieza, Casilla casilla) {
        Coordenada coord = casilla.getCoordenada();
        throw new PosicionOcupadaException(coord.getX(),coord.getY());
    }

    @Override
    public EstadoCasilla resolverEmergenciaIniciarTurno() {
        this.pieza.recibirAtaque(new DanioColision());
        return new EstadoOcupada(this.pieza);
    }

    @Override
    public void serSeleccionadoPor(Seleccionador seleccionador) {
        pieza.serSeleccionadoPor(seleccionador);
    }

    @Override
    public EstadoCasilla limpiarCasilla() {
        return new EstadoEmergencia(this.vekEnterrado);
    }
}
