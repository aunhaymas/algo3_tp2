package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Direccion;
import edu.fiuba.algo3.modelo.Recorrer;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeEfectivo;
import edu.fiuba.algo3.modelo.empujes.EmpujeNulo;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.Recorrer;

public abstract class Ataque implements Recorrer {
    protected int danio;
    protected Empuje empuje;

    public Ataque(int danio) {
        this.danio = danio;
        this.empuje = new EmpujeNulo();
    }
    public Ataque(int danio, Empuje empuje) {
        this.danio = danio;
        this.empuje = empuje;
    }

    public Ataque(int danio, Direccion direccionEmpuje) {
        this.danio = danio;
        this.empuje = new EmpujeEfectivo(direccionEmpuje.obtenerDireccion());
    }

    public int getDanio() {
        return this.danio;
    }

    public void aplicarEfecto(Unidad unidad){}

    public void efectuarAtaque(Unidad unidad) {
        unidad.recibirDaño(danio);
    }

    public abstract boolean puedeAtacar(Trayectoria trayectoria);

    @Override
    public void recorrer(Trayectoria trayectoria) {}

    public Empuje generarEmpujeDesde(Coordenada origen) {
        return this.empuje.prepararDesde(origen);
    }

    public Empuje efectuarAtaquePieza(Unidad pieza) {
		pieza.recibirDaño(danio);
		this.aplicarEfecto(pieza);
		return this.empuje;
    }
}
