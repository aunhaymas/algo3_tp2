package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.excepciones.SimboloInvalidoException;
import edu.fiuba.algo3.modelo.unidades.PiezaEdificio;
import edu.fiuba.algo3.modelo.unidades.PiezaMontania;

public class TerrenosFactory {
    
    public TipoTerreno crearTerreno(String simbolo) {
        switch (simbolo) {
            case "S":
                return new Suelo();
            case "E":
                return new Edificio();
            case "A":
                return new Agua();
            case "M":
                return new Montaña();
            case "Á":
                return new Acido();
                
            default:
                throw new SimboloInvalidoException("Tipo de terreno desconocido: " + simbolo);
        }
    }

    //para no romper los tests
    public Casilla crearCasilla(String simbolo, Coordenada coordenada, RedElectrica red) {
        switch (simbolo) {
            case "E": {
                Casilla c = new Casilla(coordenada, new Suelo());
                c.recibirPieza(new PiezaEdificio(red));
                return c;
            }
            case "M": {
                Casilla c = new Casilla(coordenada, new Suelo());
                c.recibirPieza(new PiezaMontania());
                return c;
            }
            default:
                return new Casilla(coordenada, crearTerreno(simbolo));
        }
    }
}
