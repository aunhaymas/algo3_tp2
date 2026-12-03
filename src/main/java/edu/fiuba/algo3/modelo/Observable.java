package edu.fiuba.algo3.modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Observable {
    private List<Observer> vistas = new ArrayList<>();


    public void agregarObserver(Observer o) {
        vistas.add(o);
    }

    public void notificarTodos() {
        for (Observer vista : vistas) {
            vista.update(this);
        }
    }
}
