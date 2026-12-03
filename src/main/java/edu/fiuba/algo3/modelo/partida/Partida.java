package edu.fiuba.algo3.modelo.partida;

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
        this.faseActual= this.faseActual.avanzarFase(this);
        limpiarTableroDeUnidadesMuertas();
    }

    //fase vek
    public void anunciarAtaquesVek(){
        this.emergenciaTurnos.get(0).solicitarEmergenciaEn(tablero);
        this.jugadorVek.anunciarAtaques(this.tablero);
    }

    public void ejecutarAtaquesVek(){
        this.jugadorVek.ejecutarAtaques(this.tablero);
        // aca tiene sentido que se verifique
        verificarGameOver();
    }

    public void siguienteTurno(){
        this.turnoActual+=1;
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
        this.faseActual.seleccionarMech(mechSeleccionado, coordenada);
    }

    public boolean mechCoordenadaSeleccionada(Coordenada coordenada) {
        return this.faseActual.mechCoordenadaSeleccionada(coordenada);
    }

    public boolean coordenadaEsObjetivoDeAlguno(Coordenada coordenada) {
        return this.jugadorVek.esObjetivoDeAlguno(coordenada);
    }

    public void moverMechSeleccionado(Coordenada destino) {
        this.faseActual.moverMech(tablero, destino);
    }
    public void atacar(Coordenada objetivo){
        this.faseActual.atacar(this.tablero, objetivo);
        limpiarTableroDeUnidadesMuertas();
    }

    public void deshacerMovimiento() {
        this.faseActual.deshacer(this);
    }

    public void terminarTurno(){
        this.faseActual = faseActual.terminarTurno();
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
}
