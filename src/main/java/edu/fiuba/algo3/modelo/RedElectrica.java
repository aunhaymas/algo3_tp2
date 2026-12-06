package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.excepciones.IntegridadInicialInvalidoException;
import edu.fiuba.algo3.modelo.excepciones.PuntosVidaInvalidoException;

public class RedElectrica {
    private int vida;

    public RedElectrica() {
        this.vida=50;
    }

    public void edificioDestruido(){
        this.vida--;
    }
    public boolean estaDestruida(){
        return this.vida<1;
    }
    public RedElectrica(int conIntegridad){
        if (conIntegridad<1){
            throw new IntegridadInicialInvalidoException("La integridad de la red electrica inicial debe ser mayor a 0");
        }
        this.vida = conIntegridad;
    }
    public int integridadActual(){
        return Math.max(0,vida);
    }
}
