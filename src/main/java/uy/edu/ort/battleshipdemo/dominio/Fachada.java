package uy.edu.ort.battleshipdemo.dominio;

import java.util.List;

public class Fachada {
    private static Fachada instancia;
    private final Sistema sistema = new Sistema();

    private Fachada() {
        Precarga.cargar(sistema);
    }

    public static Fachada getInstancia() {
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
}