package edu.fiuba.algo3.modelo.tablero;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.unidades.Pieza;

public class CasillaNula extends Casilla {
    public CasillaNula(){
        super(new Coordenada(-1,-1));
    }
    @Override
    public boolean estaLibre() {
        return false;
    }

    @Override
    public void recibirEmpuje(Casilla origen, Pieza pieza) {

    }
    @Override
    public void moverContenidoA(Casilla destino) {

    }

}
