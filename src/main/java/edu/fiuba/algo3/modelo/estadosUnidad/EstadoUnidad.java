package edu.fiuba.algo3.modelo.estadosUnidad;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeEfectivo;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public abstract class EstadoUnidad {
	public abstract int calcularDañoRecibido(int dañoBase);
	public abstract boolean puedeAtacar();
	public abstract boolean estaContaminado();
	public  abstract boolean estaDestruida();
}
