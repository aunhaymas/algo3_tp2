package edu.fiuba.algo3.partida;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.excepciones.PosicionOcupadaException;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.mechs.MechDeCombate;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.modelo.unidades.PiezaEdificio;
import edu.fiuba.algo3.modelo.veks.Vek;
import edu.fiuba.algo3.modelo.veks.Avispon;

public class VekSeMueveAEdificioDestruidoYAtacaTest {
    @Test
    void vekSeMueveAEdificioDestruidoYAtaca() {
        // Arrage
        // Crea un tablero con Casilla edificio
        ParserTablero parserTablero = new ParserTablero(new TerrenosFactory());
        Tablero tablero = parserTablero.parsear(List.of(
                "ESSSSSSS",
                "SSSSSSSS",
                "SSSSSSSS",
                "SSSSSESS",
                "SSSSSSSS",
                "SSSSSSSS",
                "SSSSSSSS",
                "SSSSSSSS"
        ));
        RedElectrica red = new RedElectrica();
        
        // Crea un vek y lo posiciona en el tablero
        Vek vek = new Avispon();
        tablero.colocarPieza(vek, new Coordenada(3, 3));
        // Crea un edificio y lo posiciona en la casilla edificio
        PiezaEdificio edificio1 = new PiezaEdificio(red);
        tablero.colocarPieza(edificio1, new Coordenada(5, 3));
        PiezaEdificio edificio2 = new PiezaEdificio(red);
        tablero.colocarPieza(edificio2, new Coordenada(1, 1));
        // Crea un mech y lo posiciona en el tablero, en una posicion cercana al edificio
        Mech mech = new MechDeCombate();
        tablero.colocarPieza(mech, new Coordenada(6, 1));
        // Crea una partida con el tablero, el vek y el mech
        Partida partida = new Partida(tablero, red, List.of(mech));

        // Act 1
        // Vek destruye el edificio. No pasa nada.
        partida.avanzarFase(); // Fase vek
        partida.avanzarFase(); // Fase mech
        partida.avanzarFase(); // Fase resolucion. Vek deberia atacar el edificio
        partida.avanzarFase(); // Fase emergencia.

        // En este test, el edificio1 debió ser destruido, 
        assertTrue(edificio1.estaDestruida());
        Coordenada coordenadaVek = tablero.obtenerCasilla(vek).getCoordenada();
        assertEquals(6, coordenadaVek.getX()); // Avispon salta a la siguiente casilla libre
        assertEquals(3, coordenadaVek.getY());
        Casilla oldCasillaVek = tablero.obtenerCasilla(new Coordenada(3,3));
        // Como vek saltó, esta casilla debería estar libre.
        assertTrue(oldCasillaVek.estaLibre());

        partida.terminarTurno(); // El error de PosicionOcupadaException fue hallado aqui.

        // Act 2
        // Vek se mueve a la casilla del edificio destruido y ataca al mech.
        partida.avanzarFase(); // Fase vek.
        partida.avanzarFase(); // Fase mech.
        partida.avanzarFase(); // Fase resolucion. Vek deberia atacar el edificio
        partida.avanzarFase(); // Fase emergencia.

        // Assert
    }
}
