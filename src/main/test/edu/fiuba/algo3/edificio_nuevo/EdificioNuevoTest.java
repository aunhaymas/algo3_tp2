package edu.fiuba.algo3.edificio_nuevo;

import org.junit.Test;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.unidades.EdificioNuevo;
import edu.fiuba.algo3.modelo.ataques.Ataque;
import edu.fiuba.algo3.modelo.ataques.AtaqueAcido;
import edu.fiuba.algo3.modelo.partida.CosechadorDeBajas;
import edu.fiuba.algo3.modelo.terrenos.Suelo;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import static org.junit.jupiter.api.Assertions.*;

public class EdificioNuevoTest {
    @Test 
    public void edificioNuevoNoMuereDeUnGolpeD1Dano() {
        RedElectrica redElectrica = new RedElectrica();
        Pieza edificio_nuevo = new EdificioNuevo(redElectrica);

        // Recibe un ataque
        Ataque acido = new AtaqueAcido(); 
        edificio_nuevo.recibirAtaque(acido);

        // Edificio pierde su vida, pero no muere
        assertFalse(edificio_nuevo.estaDestruida());
        assertEquals(1, edificio_nuevo.getVida());
        assertEquals(4, redElectrica.integridadActual());
    }

    @Test
    public void edificioEsDestruidoEsObstaculo() {
        RedElectrica redElectrica = new RedElectrica();
        Pieza edificioNuevo = new EdificioNuevo(redElectrica);

        // Colocar en una casilla
        Casilla casilla = new Casilla(new Coordenada(0, 0), new Suelo());
        casilla.recibirPieza(edificioNuevo);

        // Act
        Ataque ataqueAcido = new AtaqueAcido();
        // Ataca hasta destruir
        edificioNuevo.recibirAtaque(ataqueAcido);
        edificioNuevo.recibirAtaque(ataqueAcido);

        // Corre la Parca
        casilla.serSeleccionadoPor(new CosechadorDeBajas());
        
        assertFalse(casilla.estaLibre());
        assertEquals(0, edificioNuevo.getVida());
    }
}
