package edu.fiuba.algo3.modelo.estadosUnidad;

public class DefensaNormal implements Defensa{
    @Override
    public int calcularDanioRecibido(int danio) {
        return danio;
    }

    @Override
    public boolean estaContaminada() {
        return false;
    }
}
