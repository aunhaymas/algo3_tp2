package edu.fiuba.algo3.modelo.partida;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.tablero.LectorArchivo;
import edu.fiuba.algo3.modelo.tablero.ParserEmergencias;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.unidades.ParserUnidades;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.unidades.UbicadorUnidadesIniciales;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.unidades.UnidadesFactory;

import java.nio.file.Path;

public class ArmadorDePartida {

    private final LectorArchivo lector;
    private final ParserTablero parserMapa;
    private final ParserUnidades parserUnidades;
    private final UbicadorUnidadesIniciales ubicadorUnidades;
    private final ParserEmergencias parserEmergencias; // nuevo parser

    public ArmadorDePartida(LectorArchivo lector, ParserTablero parserMapa, ParserUnidades parserUnidades) {
        this(lector, parserMapa, parserUnidades, new ParserEmergencias(new UnidadesFactory()));
    }

    public ArmadorDePartida(LectorArchivo lector, ParserTablero parserMapa,
                            ParserUnidades parserUnidades, ParserEmergencias parserEmergencias) {
        this.lector = lector;
        this.parserMapa = parserMapa;
        this.parserUnidades = parserUnidades;
        this.parserEmergencias = parserEmergencias;
        this.ubicadorUnidades = new UbicadorUnidadesIniciales();
    }
    public Partida armarPartida(Path archivoMapa, Path archivoUnidades) {
        return armarPartida(archivoMapa, archivoUnidades, List.of(new SinEmergencia()));
    }

    public Partida armarPartida(Path archivoMapa, Path archivoUnidades, Path archivoEmergencias) {
        List<SolicitudEmergencia> emergencias = parserEmergencias.parsear(lector.leerArchivo(archivoEmergencias));
        return armarPartida(archivoMapa, archivoUnidades, emergencias);
    }

    private Partida armarPartida(Path archivoMapa, Path archivoUnidades, List<SolicitudEmergencia> emergencias) {
        RedElectrica red = new RedElectrica();
        Tablero tablero = parserMapa.parsear(lector.leerArchivo(archivoMapa), red);
        Map<Coordenada, Pieza> unidades = parserUnidades.parsear(lector.leerArchivo(archivoUnidades));

        ubicadorUnidades.ubicar(unidades, tablero);

        List<Mech> mechs = new ArrayList<>();
        tablero.serSeleccionadorPor(new Seleccionador() {
            @Override
            public void seleccionarMech(Mech mech) {
                mechs.add(mech);
            }
        });

        return new Partida(tablero, red, mechs, emergencias);
    }

}
