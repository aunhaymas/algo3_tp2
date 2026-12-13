package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Seleccionador;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.Edificio;
import edu.fiuba.algo3.modelo.unidades.Pieza;
import edu.fiuba.algo3.modelo.unidades.PiezaEdificio;
import edu.fiuba.algo3.modelo.unidades.PiezaMontania;
import edu.fiuba.algo3.modelo.veks.Vek;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;


public class VistaPieza implements Seleccionador {
    private final Canvas canvas;
    private Coordenada coordenadaActual;

    public VistaPieza(Canvas canvas) {
        this.canvas = canvas;
    }

    public void dibujarEn(Casilla casilla) {
        this.coordenadaActual = casilla.getCoordenada();
        casilla.serSeleccionadoPor(this);
    }

    @Override
    public void seleccionarEdificio(PiezaEdificio edificio) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.DARKGRAY);
        gc.fillRect(getX(), getY(), 30, 30);
    }

    @Override
    public void seleccionarMontania(PiezaMontania montania) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BROWN);
        gc.fillRect(getX(), getY(), 30, 30);
    }

    @Override
    public void seleccionarMech(Mech mech) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.RED);
        gc.fillOval(getX(), getY(), 30, 30);

        gc.setFill(Color.WHITE);
        gc.fillText(String.valueOf(mech.getVida()), getX() + 11, getY() + 20);

        gc.setFill(Color.BLACK);
        gc.fillText(mech.nombre(), getX() - 12, getY() + 40);

    }

    @Override
    public void seleccionarVek(Vek vek) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.GREEN);
        gc.fillOval(getX(), getY(), 30, 30);
        gc.setFill(Color.WHITE);
        gc.fillText(String.valueOf(vek.getVida()), getX() + 11, getY() + 20);

        gc.setFill(Color.BLACK);
        gc.fillText(vek.nombre(), getX() - 12, getY() + 40);
    }

    @Override
    public void seleccionarCasilla(Casilla casilla) {
        this.coordenadaActual = casilla.getCoordenada();
    }

    private int getX() { return this.coordenadaActual.getX() * 60 + 15; }
    private int getY() { return this.coordenadaActual.getY() * 60 + 15; }
}