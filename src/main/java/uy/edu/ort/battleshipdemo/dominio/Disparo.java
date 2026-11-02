package uy.edu.ort.battleshipdemo.dominio;

public abstract class Disparo {
    private final Celda celda;

    protected Disparo(Celda celda) {
        this.celda = celda;
    }

    public Celda getCelda() {
        return celda;
    }

    public void registrar(Jugador atacante) {
    }
}