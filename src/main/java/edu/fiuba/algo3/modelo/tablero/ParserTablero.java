package edu.fiuba.algo3.modelo.tablero;

import java.util.List;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.excepciones.MapaInvalidoException;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.modelo.terrenos.TipoTerreno;

import java.util.ArrayList;

public class ParserTablero {
    private final TerrenosFactory fabricaTerrenos;
    private static final int LARGO_PREDEFINIDO = 8;
    private static final int ANCHO_PREDEFINIDO = 8;

    public ParserTablero(TerrenosFactory fabricaTerrenos) {
        this.fabricaTerrenos = fabricaTerrenos;
    }

    public Tablero parsear(List<String> lineas) {
        validarVacio(lineas);
        validarMapa8x8(lineas);
        
        int filas = LARGO_PREDEFINIDO;
        int columnas = ANCHO_PREDEFINIDO;
        List<Casilla> casillas = new ArrayList<>();

        for (int i = 0; i < filas; i++) {
            String linea = lineas.get(i);
            for (int j = 0; j < columnas; j++) {
                char simbolo = linea.charAt(j);
                TipoTerreno terreno = fabricaTerrenos.crearTerreno(String.valueOf(simbolo));
                Coordenada coordenada = new Coordenada(j, i);
                Casilla casilla = new Casilla(coordenada,terreno);
                casillas.add(casilla);
            }
        }

        return new Tablero(casillas);
    }

    private void validarVacio(List<String> lineas) {
    if (lineas.isEmpty()) {
        throw new MapaInvalidoException("El archivo de mapa está vacío");
        }
    }

    private void validarMapa8x8(List<String> lineas) {
        if (lineas.size() != LARGO_PREDEFINIDO) {
            throw new MapaInvalidoException("El mapa debe tener " + LARGO_PREDEFINIDO + " filas");
        }
        for (String linea : lineas) {
            if (linea.length() != ANCHO_PREDEFINIDO) {
                throw new MapaInvalidoException("Cada fila del mapa debe tener " + ANCHO_PREDEFINIDO + " columnas");
            }
        }
    }

    public Tablero parsear(List<String> lineas, RedElectrica red) {
        validarVacio(lineas);
        validarMapa8x8(lineas);

        List<Casilla> casillas = new ArrayList<>();
        for (int i = 0; i < LARGO_PREDEFINIDO; i++) {
            String linea = lineas.get(i);
            for (int j = 0; j < ANCHO_PREDEFINIDO; j++) {
                char simbolo = linea.charAt(j);
                Coordenada coordenada = new Coordenada(j, i);
                Casilla casilla = fabricaTerrenos.crearCasilla(String.valueOf(simbolo), coordenada, red);
                casillas.add(casilla);
            }
        }
        return new Tablero(casillas);
    }

}
