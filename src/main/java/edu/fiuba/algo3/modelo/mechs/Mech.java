package edu.fiuba.algo3.modelo.mechs;

import edu.fiuba.algo3.modelo.*;
import edu.fiuba.algo3.modelo.estadosUnidad.Defensa;
import edu.fiuba.algo3.modelo.estadosUnidad.EstadoUnidad;
import edu.fiuba.algo3.modelo.excepciones.*;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.ataques.*;
import edu.fiuba.algo3.modelo.unidades.Atacable;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Mech extends Unidad {
	protected Ataque ataque;
	private boolean yaSeMovio=false;
	private boolean yaAtaco;
	private boolean yaCanceloMovimiento;
	private static  class MementoMech implements Memento{
		private final EstadoUnidad estadoUnidad;
		private final Defensa defensa;
		private MementoMech(EstadoUnidad estadoUnidad, Defensa defensa){
			this.estadoUnidad = estadoUnidad;
            this.defensa = defensa;
        }
		@Override
		public void restaurarEstadoEn(Mech mech) {
			mech.estadoUnidad = this.estadoUnidad;
			mech.defensa = this.defensa;
		}
	}
	public Mech() {
		super(3,3);
		ataque = new AtaqueNulo();
	}

	public Mech(int vida, int movimientos, Ataque ataque) {
		super(vida, movimientos);
		this.ataque = ataque;
	}

	@Override
	public void entrarEn(Casilla casilla) {
		casilla.aplicarEfecto(this);
	}

	@Override
	public String nombre() {
		return "Mech";
	}

	@Override
	public void notificarEmpuje(Coordenada direccion) {

	}

	@Override
	public void serSeleccionadoPor(Seleccionador seleccionador) {
		seleccionador.seleccionarMech(this);
	}

	public void moverseA(Trayectoria trayectoria) {
		validarMovimiento(trayectoria);
		trayectoria.ejecutarTraslado();
		yaSeMovio=true;
	}
	private void validarMovimiento(Trayectoria trayectoria){
		if (yaAtaco) {
			throw new UnidadYaAtacoException("El Mech no puede moverse después de atacar");
		}
		if (yaSeMovio){
			throw new UnidadYaSeMovioException("El Mech ya se movio!");
		}
		if (trayectoria.logitud()>this.movimientos){
			throw new MovimientoExcedidoException("El movimiento requerido excede el movimiento maximo del Mech");
		}
		if (trayectoria.tieneObstaculos()){
			throw new MovimientoInvalidoException("Hay obstaculos en el camino!");
		}
	}

	public void atacar(Tablero tablero, Coordenada coordenada) {
		if (yaAtaco){
			throw new UnidadYaAtacoException("Mech ya ataco");
		}
		if (!this.puedeAtacar()) {
			throw new UnidadSumergidaException("El Mech no puede atacar.");
		}
		tablero.procesarAtaque(this, coordenada);
		yaAtaco=true;
	}

	public void recorrer(Trayectoria trayectoria) {
		ataque.recorrer(trayectoria);
	}

	public void atacar(Atacable objetivo) {
		if (yaAtaco){
			throw new UnidadYaAtacoException("Mech ya ataco");
		}
		if (!this.puedeAtacar()) {
            throw new UnidadSumergidaException("El Mech no puede atacar mientras está en el Agua.");
        }
		objetivo.recibirAtaque(ataque);
		yaAtaco=true;
	}

	public void atacar(Trayectoria trayectoria){

		if (!this.puedeAtacar()) {
			throw new UnidadSumergidaException("El Mech no puede atacar mientras está en el Agua.");
		}

		ataque.recorrer(trayectoria);
	}

	public void restaurarMovimiento(Trayectoria regreso) {
		// TDD: refactor a State
		yaSeMovio=false;
		if(yaAtaco){
			throw new MovimientoNoCancelable("mech no pudo deshacer su mov si ya ataco");
		}
		if (yaCanceloMovimiento){
			throw new MovimientoYaCancelado("Mech ya restauro su movimiento en este turno");
		}
		yaCanceloMovimiento = true;

		regreso.ejecutarTraslado();

	}
	public Memento guardarEstado(){
		return new MementoMech(this.estadoUnidad,this.defensa);
	}
	public void restaurarEstado(Memento memento){
		memento.restaurarEstadoEn(this);
	}
	public boolean puedeDeshacerMovimiento() {
		return this.yaSeMovio && !this.yaAtaco && !this.yaCanceloMovimiento;
	}
	public void reiniciarTurno() {
		this.yaSeMovio = false;
		this.yaAtaco = false;
		this.yaCanceloMovimiento = false;
	}

}
