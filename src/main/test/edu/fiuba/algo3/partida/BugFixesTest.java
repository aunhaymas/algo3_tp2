package edu.fiuba.algo3.partida;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.ataques.DanioColision;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.mechs.MechDeCombate;
import edu.fiuba.algo3.modelo.partida.ArmadorDePartida;
import edu.fiuba.algo3.modelo.partida.CosechadorDeBajas;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.LectorArchivo;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.Agua;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.modelo.unidades.ParserUnidades;
import edu.fiuba.algo3.modelo.unidades.PiezaEdificio;
import edu.fiuba.algo3.modelo.unidades.UnidadesFactory;
import edu.fiuba.algo3.modelo.veks.Saltador;
import edu.fiuba.algo3.modelo.veks.Vek;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestReporter;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BugFixesTest {


    @Test
    void vekParadoEnCasillaDeEdificioDestruidoPuedeMoverseYAtacarSinLanzarPosicionOcupada() {

        Casilla casillaEdificio = Casilla.crearEn(0, 0);
        Casilla casillaLibre = Casilla.crearEn(1, 0);
        Casilla casillaMech = Casilla.crearEn(2, 0);

        RedElectrica red = new RedElectrica();
        PiezaEdificio edificio = new PiezaEdificio(red);
        casillaEdificio.recibirPieza(edificio);

        Mech mech = new MechDeCombate();
        casillaMech.recibirPieza(mech);

        Tablero tablero = new Tablero(List.of(casillaEdificio, casillaLibre, casillaMech));
        Partida partida = new Partida(tablero, red, List.of(mech));

        // cualquier danio destruye al edificio
        casillaEdificio.recibirAtaque(new DanioColision());
        assertTrue(edificio.estaDestruida());
        casillaEdificio.serSeleccionadoPor(new CosechadorDeBajas());

        // Pruebo poniendo al vek dentro de la casilla edificio
        Vek saltador = new Saltador();
        casillaEdificio.recibirPieza(saltador);

        assertDoesNotThrow(() -> {
            partida.avanzarFase(); // o terminarTurno() donde JugadorVek anuncia y mueve
        });
    }

    @Test
    void casoDeUsoProfesor(){
        ArmadorDePartida armador = new ArmadorDePartida(
                new LectorArchivo(),
                new ParserTablero(new TerrenosFactory()),
                new ParserUnidades(new UnidadesFactory())
        );
        Partida partida = armador.armarPartida(
                Path.of("src/main/java/edu/fiuba/algo3/inicializacion/mapa.txt"),
                Path.of("src/main/java/edu/fiuba/algo3/inicializacion/unidades.txt"),
                Path.of("src/main/java/edu/fiuba/algo3/inicializacion/emergencias.txt")
        );
        partida.avanzarFase();
        partida.seleccionarMechEn(new Coordenada(1,1));//mech artilleria
        partida.atacar(new Coordenada(1,6)); // ataca a avispon
        partida.terminarTurno();//siguiente turno
        partida.seleccionarMechEn(new Coordenada(1,1));//mech artilleria
        partida.atacar(new Coordenada(1,2)); // ataca a avispon de  nuevo
        assertTrue(partida.hayMechEn(new Coordenada(1,0)));
        partida.terminarTurno(); // terminamos turno normalmente
        partida.terminarTurno(); // aca se produce el bug

    }
    @Test
    void mechSeMueveDesdeAguaASueloYpuedeAtacar(){
        Mech mechCombate = new MechDeCombate();
        Casilla agua = new Casilla(new Coordenada(0,0),new Agua());
        Casilla suelo = Casilla.crearEn(0,1);
        Casilla objetivo = Casilla.crearEn(0,2);
        agua.recibirPieza(mechCombate);
        Trayectoria camino = new Trayectoria(List.of(agua,suelo));
        mechCombate.moverseA(camino);
        mechCombate.atacar(objetivo);
    }
}
