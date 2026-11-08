package uy.edu.ort.battleshipdemo.observador;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Observable {
    private final List<Observador> observadores = new CopyOnWriteArrayList<>();

    public void agregarObservador(Observador obs) {
        if (!observadores.contains(obs)) {
            observadores.add(obs);
        }
    }

    public void quitarObservador(Observador obs) {
        observadores.remove(obs);
    }

    public void notificar(Object evento) {
        for (Observador obs : observadores) {
            try {
                obs.actualizar(evento, this);
            } catch (Exception e) {
                System.err.println("Error al notificar: " + e.getMessage());
            }
        }
    }
}