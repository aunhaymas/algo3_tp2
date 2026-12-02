package edu.fiuba.algo3.movimiento;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.mechs.MechDeCanon;
import edu.fiuba.algo3.modelo.mechs.MechDeCombate;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.veks.Saltador;
import edu.fiuba.algo3.modelo.veks.Vek;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AccionesMechPartidaTest {

    @Test
    void seSeleccionarUnMechenFaseJugadorParaMoverse() {
        Casilla origen = Casilla.crearEn(0, 0);
        Casilla destino = Casilla.crearEn(0, 1);
        Mech mech = new MechDeCombate();
        origen.recibirPieza(mech);

        Tablero tablero = new Tablero(List.of(origen,destino));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));
        // Fases: vek-jugador-resolucion-emergencia
        // primera fase avanza, de fase vek a fase jugador
        partida.avanzarFase();

        //estamos en fase de jugador
        partida.seleccionarMechEn(new Coordenada(0, 0));
        partida.moverMechSeleccionado(new Coordenada(0,1));
        assertFalse(origen.tiene(mech));
        assertTrue(destino.tiene(mech));
    }

    @Test
    void seSeleccionarUnMechenUnaFaseDistintaAlJugador() {
        Casilla origen = Casilla.crearEn(0, 0);
        Casilla destino = Casilla.crearEn(0, 1);
        Mech mech = new MechDeCombate();
        origen.recibirPieza(mech);

        Tablero tablero = new Tablero(List.of(origen,destino));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));
        // Fases: vek-jugador-resolucion-emergencia
        //estamos en fase de Vek
        partida.seleccionarMechEn(new Coordenada(0, 0));
        partida.moverMechSeleccionado(new Coordenada(0,1));
        assertTrue(origen.tiene(mech));
        assertFalse(destino.tiene(mech));
    }
    @Test
    void seSeleccionaUnMechCannonYSeAtacaAVekSaltador(){
        Casilla origen = Casilla.crearEn(0, 0);
        Casilla destino = Casilla.crearEn(0, 1);
        Mech mech = new MechDeCanon(); // 1 de danio
        Vek vek = new Saltador();   // 2 de vida

        origen.recibirPieza(mech);
        destino.recibirPieza(vek);

        Tablero tablero = new Tablero(List.of(origen,destino));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));

        // Fases: vek-jugador-resolucion-emergencia
        //estamos en fase de Vek. entonces no se puede seleccionar nada
        // asi que avanzo de fase
        partida.avanzarFase();

        partida.seleccionarMechEn(new Coordenada(0, 0));
        partida.atacar(new Coordenada(0,1));
        assertEquals(1,vek.getVida());
        assertFalse(destino.estaLibre());
    }
    @Test
    void enFaseJugadorSePuedeDeshacerElMovimientoDeUnMechQueTodaviaNoAtaco() {
        Casilla origen = Casilla.crearEn(0, 0);
        Casilla destino = Casilla.crearEn(0, 1);
        Mech mech = new MechDeCombate();
        origen.recibirPieza(mech);

        Tablero tablero = new Tablero(List.of(origen, destino));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));
        partida.avanzarFase(); // entra a FaseJugador

        partida.seleccionarMechEn(new Coordenada(0, 0));
        partida.moverMechSeleccionado(new Coordenada(0, 1));
        assertTrue(destino.tiene(mech));

        partida.deshacerMovimiento();

        assertTrue(origen.tiene(mech));
        assertFalse(destino.tiene(mech));
    }

    @Test
    void unMechQueSeMovioPuedeAtacarEnElMismoTurno() {
        Casilla destinoMech = Casilla.crearEn(0, 0);
        Casilla origenMech = Casilla.crearEn(0, 1);// los pongo al lado asi el vek no se mueve
        Casilla casillaVek = Casilla.crearEn(0, 2);

        Mech mech = new MechDeCanon(); //
        Vek vek = new Saltador();

        origenMech.recibirPieza(mech);
        casillaVek.recibirPieza(vek);

        Tablero tablero = new Tablero(List.of(destinoMech, origenMech, casillaVek));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));


        partida.avanzarFase();

        // selecciono al mech, lo alejo del vek y ataco
        partida.seleccionarMechEn(new Coordenada(0, 1));
        partida.moverMechSeleccionado(new Coordenada(0, 0));
        partida.atacar(new Coordenada(0, 2));

        assertEquals(1, vek.getVida());
        assertTrue(destinoMech.tiene(mech));
    }
}
