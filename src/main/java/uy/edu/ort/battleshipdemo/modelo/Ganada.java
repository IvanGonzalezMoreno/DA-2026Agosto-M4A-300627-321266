package uy.edu.ort.battleshipdemo.modelo;

public class Ganada extends EstadoBatalla {
    public Ganada() {
        super("Ganada");
    }

    @Override
    public boolean esGanada() {
        return true;
    }
}