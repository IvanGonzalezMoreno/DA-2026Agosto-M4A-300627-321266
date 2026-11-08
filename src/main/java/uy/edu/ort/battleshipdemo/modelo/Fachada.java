package uy.edu.ort.battleshipdemo.modelo;

import java.util.List;

import uy.edu.ort.battleshipdemo.observador.Observador;

public class Fachada {
    private static Fachada instancia;
    private final Sistema sistema = new Sistema();

    private Fachada() {
        Precarga.cargar(sistema);
    }

    public static synchronized Fachada getInstancia() {
        if (instancia == null)
            instancia = new Fachada();
        return instancia;
    }

    public List<TipoBarco> getTiposBarco() {
        return sistema.getTiposBarco();
    }

    public List<TacticaDeJuego> getTacticas() {
        return sistema.getTacticas();
    }

    public List<Batalla> getBatallas() {
        return sistema.getBatallas();
    }

    public int getTotalGanadas() {
        return sistema.getTotalGanadas();
    }

    public int getTotalPerdidas() {
        return sistema.getTotalPerdidas();
    }

    public int getPromedioGanadas() {
        return sistema.getPromedioGanadas();
    }

    public void agregarObservador(Observador obs) {
        sistema.agregarObservador(obs);
    }

    public void quitarObservador(Observador obs) {
        sistema.quitarObservador(obs);
    }
}