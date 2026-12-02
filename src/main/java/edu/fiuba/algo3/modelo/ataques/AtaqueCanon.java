package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Direccion;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.empujes.Empuje;
import edu.fiuba.algo3.modelo.empujes.EmpujeEfectivo;

public class AtaqueCanon extends Ataque {
    public AtaqueCanon() {
        super(1);
    }

    public AtaqueCanon(Direccion direccion) {
        super(1, new EmpujeEfectivo(direccion.obtenerDireccion()));
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return true;
    }

    @Override
    public void recorrer(Trayectoria trayectoria) {
        // Deberia recorrer todas las casillas hasta que una NO este libre, De ahi hit!. 
        Casilla hit = trayectoria.devolverPrimeraCasillaNoLibre();
        this.empuje = new EmpujeEfectivo(trayectoria.getDireccion().obtenerDireccion());
        hit.recibirAtaque(this);
    }
}
