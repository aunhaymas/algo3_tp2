package edu.fiuba.algo3.modelo.estadosUnidad;

public interface Defensa {
    int calcularDanioRecibido(int danio);
    //TODO quitar esto, solo mantenemos para que pasen los test
    boolean estaContaminada();
}
