package edu.fiuba.algo3.modelo.estadosUnidad;

public class DefensaCorroida implements Defensa{
    @Override
    public int calcularDanioRecibido(int danio) {
        return 2*danio;
    }

    @Override
    public boolean estaContaminada() {
        return true;
    }
}
