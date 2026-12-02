package edu.fiuba.algo3.modelo.tablero;

import edu.fiuba.algo3.modelo.*;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.excepciones.CoordenadaInvalidaException;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.veks.Vek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Tablero {
    
    private List<Casilla> casillas;
    private static final int LARGO_PREDEFINIDO = 8;
    private static final int ANCHO_PREDEFINIDO = 8;

    public Tablero(List<Casilla> casillas) {
        this.casillas = new ArrayList<>();
        for (Casilla casilla : casillas) {
            this.agregarCasilla(casilla);
        }
    }

    public void agregarCasilla(Casilla casilla) {
        this.casillas.add(casilla);
        casilla.setTablero(this);
    }

    public List<Casilla> iterarCasillas() {
        return this.casillas;
    }

    public Casilla obtenerCasilla(Coordenada coordenada) {
        return this.casillas.stream()
            .filter(c -> c.getCoordenada().equals(coordenada))
            .findFirst()
                .orElseGet(() -> new CasillaNula());
            
    }

    public Casilla obtenerCasilla(Pieza pieza) {
        for (Casilla casilla : casillas) {
            if (casilla.tiene(pieza)) return casilla;
        }
        throw new RuntimeException("Pieza no encontrada");
    }

    public boolean esPosicionValida(Coordenada coordenada) {
        int x = coordenada.getX();
        int y = coordenada.getY();
        return (x >= 0 && y >= 0 && x < LARGO_PREDEFINIDO && y < ANCHO_PREDEFINIDO);
    }

    public void colocarPieza(Pieza pieza, Coordenada coordenada) {
        
        if (!esPosicionValida(coordenada)) {
            throw new CoordenadaInvalidaException("La coordenada esta fuera de los limites del tablero!");
        }
        Casilla casillaObjetivo = obtenerCasilla(coordenada);
        casillaObjetivo.recibirPieza(pieza);
    }

    public boolean estaLibre(Coordenada coordenada) {
        return obtenerCasilla(coordenada).estaLibre();
    }

    public void moverPieza(Coordenada origen, Coordenada destino) {
        Casilla coordenadaOrigen = obtenerCasilla(origen);
        Casilla coordenadaDestino = obtenerCasilla(destino);
        coordenadaOrigen.moverContenidoA(coordenadaDestino);
    }

    public void atacarPosicion(Coordenada objetivo, Ataque ataque) {
        Casilla casillaObjetivo = obtenerCasilla(objetivo);
        casillaObjetivo.recibirAtaque(ataque);
    }

    public Pieza quitarPieza(Coordenada objetivo) {
        return obtenerCasilla(objetivo).removerPieza();
    }

    public Pieza obtenerPiezaEn(Coordenada coordenada) {
        return obtenerCasilla(coordenada).obtenerPieza();
    }

    public Trayectoria crearTrayectoria(Coordenada origen, Coordenada destino) {
        List<Coordenada> trayectoria = origen.trayectoriaA(destino);
        List<Casilla> casillas = trayectoria.stream().map(this::obtenerCasilla).collect(Collectors.toList());
        Direccion direccion = new Direccion(origen.direccionA(destino));
        return new Trayectoria(casillas,direccion );
    }

    public void procesarAtaque(Mech unidad, Coordenada destino) {
		Casilla origen = this.obtenerCasilla(unidad);
		Trayectoria trayectoria = this.crearTrayectoria(origen.getCoordenada(), destino);
		unidad.recorrer(trayectoria);
    }
    public List<Casilla> obtenerAdyacentes(Casilla casilla) {
        return Direccion.cardinales().stream()
                .map(casilla::obtenerAdyacente)
                .map(this::buscarCasilla)
                .flatMap(Optional::stream)
                .collect(Collectors.toList());
    }
    public Optional<Casilla> buscarCasilla(Coordenada coordenada) {
        return casillas.stream()
                .filter(casilla -> casilla.getCoordenada().equals(coordenada))
                .findFirst();
    }

    public List<Casilla> obtenerCasillas() {
        return Collections.unmodifiableList(casillas);
    }

    public void serSeleccionadorPor(Seleccionador seleccionador) {
        for (Casilla casilla : this.casillas) {
            casilla.serSeleccionadoPor(seleccionador);
        }
    }
    public void serSeleccionadorPor(Coordenada coordenada,Seleccionador seleccionador) {
        this.obtenerCasilla(coordenada).serSeleccionadoPor(seleccionador);
    }

    public void solicitarEmergenciaEn(Coordenada objetivo, Vek vek) {
        obtenerCasilla(objetivo).emergencia(vek);
    }

    public void resolverEmergencia() {
        for (Casilla casilla : this.casillas) {
            casilla.resolverEmergencia();
        }
    }

    public boolean hayMechEn(Coordenada coordenada) {
        Casilla casilla = this.obtenerCasilla(coordenada);
        if (casilla.estaLibre() || casilla.esEmergencia()) return false;
        Pieza pieza = casilla.obtenerPieza();
        return pieza instanceof Mech;
    }
}
