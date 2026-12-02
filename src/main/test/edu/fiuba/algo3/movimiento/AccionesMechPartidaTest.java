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
    @Test
    void alPasarAlTurnoDosElMechPuedeVolverAMoverseYAtacar() {
        Casilla casilla1 = Casilla.crearEn(0, 0);
        Casilla casilla2 = Casilla.crearEn(0, 1);
        Casilla casillaVek = Casilla.crearEn(0, 2);
        Mech mech = new MechDeCanon(); // 3 vida
        Vek vek = new Saltador();//2 danio
        casilla2.recibirPieza(mech);
        casillaVek.recibirPieza(vek);

        Tablero tablero = new Tablero(List.of(casilla1, casilla2, casillaVek));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));

        // vek se acerca y anuncia ataque
        partida.avanzarFase(); // FaseJugador
        partida.seleccionarMechEn(new Coordenada(0, 1));
        // mech se aleja una casilla para evitar el danio
        partida.moverMechSeleccionado(new Coordenada(0, 0));

        // mech ataca y empuja al vek
        partida.atacar(new Coordenada(0, 2));

        // controlador explicitamente llama a terminar el turno del jugador
        partida.terminarTurno(); // faseJugador->Resolucion
        // vek ejecuta su ataque, su ataque se movio con el, ataca la casilla (0,1)
        partida.avanzarFase(); // faseResolucion->Emergencia

        // vek se vuelve a acercar al jugador y anuncia su ataque
        partida.avanzarFase(); // fasevek -> FaseJugador

        // se selecciona al mech y se vuelve a empujar al vek
        partida.seleccionarMechEn(new Coordenada(0, 0));
        partida.atacar(new Coordenada(0, 1));

        assertTrue(casilla1.tiene(mech));
        assertEquals(3, mech.getVida());
        assertEquals(1, vek.getVida());
        assertTrue(casillaVek.tiene(vek));
    }
}
