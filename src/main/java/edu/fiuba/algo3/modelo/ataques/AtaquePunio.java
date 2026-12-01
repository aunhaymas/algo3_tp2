package edu.fiuba.algo3.modelo.ataques;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Direccion;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.empujes.EmpujeEfectivo;
import edu.fiuba.algo3.modelo.excepciones.ObjetoFueraDeRangoException;

public class AtaquePunio extends Ataque {
    public AtaquePunio() {
        super(2);
    }
    
    public AtaquePunio(Direccion direccion) {
        super(2, new EmpujeEfectivo(direccion.obtenerDireccion()));
    }

    @Override
    public boolean puedeAtacar(Trayectoria trayectoria) {
        return trayectoria.logitud()==1;
    }

    @Override
    public void recorrer(Trayectoria trayectoria) {
        // Trayectoria no debe tener longitud mayor a 2.
        if (!trayectoria.esTrayectoriaCorta()) {
            throw new ObjetoFueraDeRangoException();
        } else {
            Casilla destino = trayectoria.getDestino();
            this.empuje = new EmpujeEfectivo(trayectoria.getDireccion().obtenerDireccion());
            destino.recibirAtaque(this);
        }
    }
}
