package uy.edu.ort.battleshipdemo.dominio;

public class Hundido extends Disparo {
    private final Barco barco;

    public Hundido(Celda celda, Barco barco) {
        super(celda);
        this.barco = barco;
    }
}