package uy.edu.ort.battleshipdemo.modelo;

public class Perdida extends EstadoBatalla {
    public Perdida() {
        super("Perdida");
    }

    @Override
    public boolean esPerdida() {
        return true;
    }
}