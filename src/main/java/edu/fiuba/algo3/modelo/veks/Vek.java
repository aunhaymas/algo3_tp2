package edu.fiuba.algo3.modelo.veks;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.unidades.TerrestreVek;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.veks.comportamiento.*;
import edu.fiuba.algo3.modelo.ataques.*;

import java.util.List;

public class Vek extends Unidad {
	AnuncioDeAtaque anuncioAtaque;
	private final EvaluadorVek evaluadorOpciones = new EvaluadorVek();

	// Temporal
	public Vek() {
		this(3, 3);
		this.ataque = new AtaqueNulo();
	}

	public Vek(int vida, int movimientos) {
		super(vida, movimientos);
		this.anuncioAtaque = new AnuncioNulo();
		this.ataque = new AtaqueNulo();
		this.tipoMovimiento = new TerrestreVek();
	}

	@Override
	public void entrarEn(Casilla casilla) {
		casilla.aplicarEfecto(this);
	}

	@Override
	public String nombre() {
		return "Vek";
	}

	@Override
	public void notificarEmpuje(Coordenada direccion) {
		anuncioAtaque.desplazarAtaque(direccion);
	}

	@Override
	public void serSeleccionadoPor(Seleccionador seleccionador) {
		seleccionador.seleccionarVek(this);
	}


	@Override
    public void sumergir() {
        this.recibirDaño(this.vida); 
    }

    public AnuncioDeAtaque anunciarAtaque(Coordenada objetivo) {
		this.anuncioAtaque = new AnuncioReal(this,objetivo);
		return this.anuncioAtaque;
	}

	public AnuncioDeAtaque tomarDecision(List<Opcion> opciones) {
		// la estrategia evaluador decide que opcion es la mejor
		return this.evaluadorOpciones.tomarDecision(opciones,this);
	}

}
