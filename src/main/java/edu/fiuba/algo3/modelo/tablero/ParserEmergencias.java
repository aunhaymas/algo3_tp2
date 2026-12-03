package edu.fiuba.algo3.modelo.tablero;

import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.excepciones.FormatoArchivoUnidadesInvalidoException;
import edu.fiuba.algo3.modelo.partida.EmergenciaTurno;
import edu.fiuba.algo3.modelo.partida.SolicitudEmergencia;
import edu.fiuba.algo3.modelo.unidades.UnidadesFactory;
import edu.fiuba.algo3.modelo.veks.Vek;

import java.util.ArrayList;
import java.util.List;

public class ParserEmergencias {
    private final UnidadesFactory unidadesFactory;
    public ParserEmergencias(UnidadesFactory unidadesFactory) {
        this.unidadesFactory = unidadesFactory;
    }

    public List<SolicitudEmergencia> parsear(List<String> lineas) {
        List<SolicitudEmergencia> emergencias = new ArrayList<>();

        for (String linea : lineas) {
            if (linea.isBlank()) continue;

            int inicioParentesis = linea.lastIndexOf('(');
            int finParentesis = linea.lastIndexOf(')');
            if (inicioParentesis == -1 || finParentesis == -1) {
                throw new FormatoArchivoUnidadesInvalidoException("Formato invalido: " + linea);
            }

            String nombreVek = linea.substring(0, inicioParentesis).trim();
            String[] partes = linea.substring(inicioParentesis + 1, finParentesis).split(",");
            if (partes.length != 2) {
                throw new FormatoArchivoUnidadesInvalidoException("Coordenadas invalidas: " + linea);
            }

            int x = Integer.parseInt(partes[0].trim());
            int y = Integer.parseInt(partes[1].trim());

            Vek vek = unidadesFactory.crearVekEmergencia(nombreVek);
            emergencias.add(new EmergenciaTurno(new Coordenada(x, y), vek));
        }

        return emergencias;
    }
}
