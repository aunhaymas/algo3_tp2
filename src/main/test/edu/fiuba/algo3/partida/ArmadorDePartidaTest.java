package edu.fiuba.algo3.partida;
import edu.fiuba.algo3.modelo.partida.ArmadorDePartida;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.LectorArchivo;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.modelo.unidades.ParserUnidades;
import edu.fiuba.algo3.modelo.unidades.UnidadesFactory;
import org.junit.jupiter.api.Test;
import java.nio.file.Path;


import static org.junit.jupiter.api.Assertions.*;

public class ArmadorDePartidaTest {
    @Test
    void armaUnaPartidaCompletaUsandoArchivos() {
        Path archivoMapa = Path.of("src/main/java/edu/fiuba/algo3/inicializacion/tableroTest.txt");
        Path archivoUnidades = Path.of("src/main/java/edu/fiuba/algo3/inicializacion/unidades.txt");
        Path archivoEmergencias = Path.of("src/main/java/edu/fiuba/algo3/inicializacion/emergencias.txt");

        ArmadorDePartida armador = new ArmadorDePartida(
                new LectorArchivo(),
                new ParserTablero(new TerrenosFactory()),
                new ParserUnidades(new UnidadesFactory())
        );

        Partida partida = armador.armarPartida(archivoMapa, archivoUnidades, archivoEmergencias);

        assertEquals(1, partida.turnoActual());
        assertEquals(5, partida.energiaRedActual());
        assertFalse(partida.esGameOver());
        partida.avanzarFase();
        partida.terminarTurno();
        partida.avanzarFase();
        partida.avanzarFase();

        assertEquals(2, partida.turnoActual());
        assertTrue(5!=partida.energiaRedActual());
    }
}