package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.Casilla;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.Observable;
import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.partida.fase.FaseTurno;
import edu.fiuba.algo3.modelo.partida.fase.FaseVek;
import edu.fiuba.algo3.modelo.tablero.Tablero;

import java.util.List;

public class Partida extends Observable {
    private Tablero tablero;
    private List<Mech> mechsVivos;
    private RedElectrica red;
    private final JugadorVek jugadorVek= new JugadorVek();
    private int turnoActual = 1;
    private FaseTurno faseActual = new FaseVek();
    private List<SolicitudEmergencia> emergenciaTurnos;
    private boolean esGameOver;
    private boolean sePerdio;
    private int veksEliminados;
    private Coordenada coordenadaSecundaria;


    public Partida(Tablero tablero) {
        this.tablero = tablero;
    }

    public Partida(Tablero tablero, RedElectrica red, List<Mech> mechs) {
        this(tablero);
        this.mechsVivos = mechs;
        this.red=red;
        this.emergenciaTurnos = List.of(new SinEmergencia());
    }
    public Partida(Tablero tablero, RedElectrica red, List<Mech> mechs, List<SolicitudEmergencia> emergenciaTurnos) {
        this(tablero,red,mechs);
        this.emergenciaTurnos = emergenciaTurnos;
    }

    public Tablero obtenerTablero() {
        return tablero;
    }

    public void avanzarFase() {
        if (esGameOver) return;
        this.faseActual= this.faseActual.avanzarFase(this);
        limpiarTableroDeUnidadesMuertas();
        notificarTodos();
    }

    //fase vek
    public void anunciarAtaquesVek(){
        if (this.turnoActual - 1 < this.emergenciaTurnos.size()) {
            this.emergenciaTurnos.get(this.turnoActual - 1).solicitarEmergenciaEn(this.tablero);
        }
        this.jugadorVek.anunciarAtaques(this.tablero);
    }

    public void ejecutarAtaquesVek(){
        this.jugadorVek.ejecutarAtaques(this.tablero);
        // aca tiene sentido que se verifique
        verificarGameOver();
    }

    public void siguienteTurno(){
        this.turnoActual+=1;
        for (Mech mech : this.mechsVivos) {
            mech.reiniciarTurno();
        }

    }

    public int turnoActual() {
        return this.turnoActual;
    }

    public boolean hayMechEn(Coordenada coordenada) {
        return this.tablero.hayMechEn(coordenada);
    }

    public boolean hayMechSeleccionado() {

        return this.faseActual.hayMechSeleccionado();
    }

    public void resolverEmergencia() {
        tablero.resolverEmergencia();
        limpiarTableroDeUnidadesMuertas();
    }

    private void verificarGameOver() {
        boolean apagon = this.red.estaDestruida();
        boolean flotaDerrotada = true;
        for (Mech mech:this.mechsVivos){
            if (!mech.estaDestruida()) flotaDerrotada =false;
        }
        boolean victoria = this.turnoActual == 5;
        this.esGameOver = apagon || flotaDerrotada || victoria;
        this.sePerdio = apagon || flotaDerrotada;

    }

    public boolean esGameOver() {
        return this.esGameOver;
    }

    public boolean sePerdio() {
        return this.sePerdio;
    }

    public void seleccionarMechEn(Coordenada coordenada) {
        SeleccionadorDeMechs seleccionadorDeMechs = new SeleccionadorDeMechs();
        this.tablero.serSeleccionadorPor(coordenada,seleccionadorDeMechs);
        Mech mechSeleccionado = seleccionadorDeMechs.obtenerMechSeleccionado();
        this.faseActual.seleccionarMech(mechSeleccionado, coordenada,this.tablero);
        notificarTodos();
    }

    public boolean mechCoordenadaSeleccionada(Coordenada coordenada) {
        return this.faseActual.mechCoordenadaSeleccionada(coordenada);
    }

    public boolean coordenadaEsObjetivoDeAlguno(Coordenada coordenada) {
        return this.jugadorVek.esObjetivoDeAlguno(coordenada);
    }

    public void moverMechSeleccionado(Coordenada destino) {
        this.faseActual.moverMech(tablero, destino);
        notificarTodos();
    }

    public void seleccionarCasillaSecundaria(Coordenada coordenada) {
        coordenadaSecundaria = coordenada;
        notificarTodos();
    }

    public boolean esCasillaSecundaria(Coordenada coordenada) {
        if (coordenadaSecundaria == null) {
            return false;
        } else {
            return (coordenada.getX() == coordenadaSecundaria.getX()) && (coordenada.getY() == coordenadaSecundaria.getY());
        }
    }

    public void atacar(Coordenada objetivo){
        this.faseActual.atacar(this.tablero, objetivo);
        limpiarTableroDeUnidadesMuertas();
        notificarTodos();
    }

    public void deshacerMovimiento() {
        this.faseActual.deshacer(this);
        notificarTodos();
    }

    public void terminarTurno(){
        limpiarTableroDeUnidadesMuertas();
        this.faseActual = this.faseActual.terminarTurno();

        while (!this.esGameOver && !this.faseActual.esperaJugador()) {
            this.faseActual = this.faseActual.avanzarFase(this);
            limpiarTableroDeUnidadesMuertas();
        }

        notificarTodos();
    }

    public int cantidadVeksEliminados() {
        return this.veksEliminados;
    }
    private void limpiarTableroDeUnidadesMuertas(){
        CosechadorDeBajas parca = new CosechadorDeBajas();
        this.tablero.serSeleccionadorPor(parca);
        this.veksEliminados += parca.veksEliminados();
    }

    public int energiaRedActual() {
        return this.red.integridadActual();
    }

    public boolean puedeDeshacerMovimiento() {
        return this.faseActual.puedeDeshacerMovimiento();
    }
}
