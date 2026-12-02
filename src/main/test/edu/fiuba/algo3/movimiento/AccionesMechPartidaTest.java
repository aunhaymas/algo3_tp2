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
        Casilla casillaEmpuje = Casilla.crearEn(0, 3);

        Mech mech = new MechDeCombate(); // punio
        Vek vek = new Saltador();        // 2 de vida

        // mech y vek estan adyacentes
        casilla2.recibirPieza(mech);
        casillaVek.recibirPieza(vek);

        Tablero tablero = new Tablero(List.of(casilla1, casilla2, casillaVek, casillaEmpuje));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));

        // turno 1
        partida.avanzarFase(); // vek anunciaAtaque en mech
        partida.seleccionarMechEn(new Coordenada(0, 1));
        partida.atacar(new Coordenada(0, 2)); // mech ataca al vek adyacente


        partida.terminarTurno(); // FaseJugador-> FaseResolucion
        partida.avanzarFase();   // FaseResolucion-> FaseEmergencia
        partida.avanzarFase();   // FaesEmergencia -> faseVek
        partida.avanzarFase();   // FaseVek -> vek se acerca al jugador

        // turno 2
        // El Mech se mueve y ataca en el nuevo turno:
        partida.seleccionarMechEn(new Coordenada(0, 1));
        partida.moverMechSeleccionado(new Coordenada(0, 0));

        assertTrue(casilla1.tiene(mech));
        assertEquals(2, partida.turnoActual());
    }

    //Al terminar la partida, el sistema muestra el resultado,
    //la cantidad de Vek eliminados y la Red Eléctrica final.
    @Test
    void AumentaElContadorDeVeksEliminadosAlMatarAunVek() {
        Casilla origenMech = Casilla.crearEn(0, 0);
        Casilla casillaVek = Casilla.crearEn(0, 1);

        Mech mech = new MechDeCombate(); // punio hace 2 de danio
        Vek vek = new Saltador();        // 2 de vida
        origenMech.recibirPieza(mech);
        casillaVek.recibirPieza(vek);

        Tablero tablero = new Tablero(List.of(origenMech, casillaVek));
        Partida partida = new Partida(tablero, new RedElectrica(), List.of(mech));
        partida.avanzarFase(); // FaseJugador

        partida.seleccionarMechEn(new Coordenada(0, 0));
        partida.atacar(new Coordenada(0, 1));

        assertTrue(vek.estaDestruida());
        assertEquals(1, partida.cantidadVeksEliminados());
        assertTrue(casillaVek.estaLibre());
    }


    @Test
    void enFinDePartidaSeConsultanBajasVeksYRedElectrica() {
        RedElectrica red = new RedElectrica(); // inicia en 5
        Mech mech = new MechDeCombate(); // 2 de danio
        Casilla origenMech = Casilla.crearEn(0, 0);
        Casilla casillaVek = Casilla.crearEn(0, 1);
        Vek vek = new Saltador(); // 2 de vida

        origenMech.recibirPieza(mech);
        casillaVek.recibirPieza(vek);

        Tablero tablero = new Tablero(List.of(origenMech, casillaVek));
        Partida partida = new Partida(tablero, red, List.of(mech));

        // Turno 1: el Mech mata al Vek
        partida.avanzarFase(); // FaseJugador
        partida.seleccionarMechEn(new Coordenada(0, 0));
        partida.atacar(new Coordenada(0, 1));

        partida.terminarTurno(); // FaseResolucion
        // 5 turnos son 20 fases. ya pasaron 2
        for (int i = 0; i < 18; i++) { // en 18 fases se cumplen los 5 turnos
            partida.avanzarFase();
        }

        assertTrue(partida.esGameOver());
        assertFalse(partida.sePerdio());
        assertEquals(1, partida.cantidadVeksEliminados());
        assertEquals(5, partida.energiaRedActual());
    }


}
