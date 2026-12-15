package edu.fiuba.algo3.comportamiento;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Trayectoria;
import edu.fiuba.algo3.modelo.ataques.AtaqueLaser;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.Suelo;
import edu.fiuba.algo3.modelo.veks.Vek;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestLaserImpactaATodasLasUnidadesEnElCamino {

    @Test
    public void laserHaceDañoAVekAMasDeSeisCasillas(){


        Vek vek = new Vek();
        Casilla casillaVek = new Casilla(new Coordenada(7,0), new Suelo());
        Mech mech = new Mech(3,3, new AtaqueLaser(1));
        Casilla casillaMech = new Casilla(new Coordenada(0,0), new Suelo());
        Tablero tablero = new Tablero(List.of(casillaVek, casillaMech));
        casillaMech.recibirPieza(mech);
        casillaVek.recibirPieza(vek);

        Trayectoria trayectoria = tablero.crearTrayectoria(casillaMech.getCoordenada(), casillaVek.getCoordenada());


        assertEquals(3, vek.getVida());
        mech.recorrer(trayectoria);


        assertEquals(2, vek.getVida());

    }

    @Test
    public void laserHaceDañoA2VekEnElCamino() {
        Vek vek1 = new Vek();
        Vek vek2 = new Vek();
        Casilla casillaVek1 = new Casilla(new Coordenada(7,0), new Suelo());
        Casilla casillaVek2 = new Casilla(new Coordenada(6, 0), new Suelo());
        Mech mech = new Mech(3,3, new AtaqueLaser(1));
        Casilla casillaMech = new Casilla(new Coordenada(0,0), new Suelo());
        Tablero tablero = new Tablero(List.of(casillaVek1, casillaMech, casillaVek2));
        casillaMech.recibirPieza(mech);
        casillaVek1.recibirPieza(vek1);
        casillaVek2.recibirPieza(vek2);

        Trayectoria trayectoria = tablero.crearTrayectoria(casillaMech.getCoordenada(), casillaVek1.getCoordenada());


        mech.recorrer(trayectoria);

        assertEquals(2, vek1.getVida());
        assertEquals(2, vek2.getVida());

    }
}
