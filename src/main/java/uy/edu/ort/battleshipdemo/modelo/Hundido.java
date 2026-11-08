package uy.edu.ort.battleshipdemo.modelo;

public class Hundido extends Disparo {
    private final Barco barco;

    public Hundido(Celda celda, Barco barco) {
        super(celda);
        this.barco = barco;
    }

    @Override
    public void registrar(Jugador atacante) {
        atacante.agregarBaja(barco);
    }
}