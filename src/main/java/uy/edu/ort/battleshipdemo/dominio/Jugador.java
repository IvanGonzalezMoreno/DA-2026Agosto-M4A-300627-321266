package uy.edu.ort.battleshipdemo.dominio;

public abstract class Jugador {
    private final Oceano oceano;
    private final Flota flota = new Flota();

    protected Jugador(Oceano oceano) {
        this.oceano = oceano;
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Flota getFlota() {
        return flota;
    }
}