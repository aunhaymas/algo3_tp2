package edu.fiuba.algo3.modelo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Trayectoria {

    private final List<Casilla> casillas;
    private final Casilla destino;
    private final Casilla origen;
    private final Direccion direccion;

    public Trayectoria(List<Casilla> casillas, Direccion direccion) {
        this.casillas = casillas;
        this.origen=casillas.get(0);
        this.destino=casillas.get(casillas.size() - 1);
        this.direccion=direccion;
    }

    public Trayectoria(List<Casilla> casillas) {
        this.casillas = casillas;
        this.origen=casillas.get(0);
        this.destino=casillas.get(casillas.size() - 1);
        this.direccion=new Direccion(new Coordenada(0,0));
    }

    public void ejecutarTraslado() {
        if (origen == destino) return;
        origen.moverContenidoA(destino);
    }

    public Direccion getDireccion(){
        return this.direccion;
    }

    public int logitud() {
        return this.casillas.size()-1;
    }

    public boolean tieneObstaculos() {
        if (this.esTrayectoriaCorta()) return false;
        List<Casilla> casillasIntermedias = casillas.subList(1, casillas.size() - 1);
        return casillasIntermedias.stream().anyMatch(casilla -> !casilla.estaLibre());
    }

    public Casilla getDestino(){
        return destino;
    }
    public Coordenada getCoordenadaDestino(){
        return this.destino.getCoordenada();
    }
    public Casilla devolverPrimeraCasillaNoLibre(){
        boolean primero = true;
        for (Casilla casilla : casillas) {
            if (primero) {
                // Saltar el primero
                primero = false;
                continue;
            }
            if (!casilla.estaLibre()) {
                return casilla;
            }
        }
        return destino;
    }

    public boolean sonCasillasAdyacentes(Direccion direccion){
        Casilla previo = null;
        for (Casilla casilla: casillas) {
            if ((previo != null) && (!previo.esAdyacente(casilla, direccion))) {
                return false;
            }
            previo = casilla;
        }
        return true;
    }

    public boolean esTrayectoriaCorta() {
        return casillas.size() <= 2;
    }

    public Trayectoria invertir() {
        List<Casilla> casillasInvertidas = new ArrayList<>(casillas);
        Collections.reverse(casillasInvertidas);
        return new Trayectoria(casillasInvertidas,direccion.invertir());
    }

    public Casilla obtenerCasilla(int indice){
        return casillas.get(indice);
    }
}
