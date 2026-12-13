package edu.fiuba.algo3.modelo.estadosUnidad;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeEfectivo;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Sumergido extends EstadoUnidad {
	@Override
    public boolean puedeAtacar() {
        return false;
    }
	@Override
	public boolean estaDestruida() {
		return false;
	}
	@Override
	public EstadoUnidad salirDelAgua() {
		return new Estable();
	}
}
