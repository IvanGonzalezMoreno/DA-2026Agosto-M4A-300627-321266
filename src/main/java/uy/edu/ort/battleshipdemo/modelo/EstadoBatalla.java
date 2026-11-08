package uy.edu.ort.battleshipdemo.modelo;

public abstract class EstadoBatalla {
    private final String nombre;

    protected EstadoBatalla(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean esGanada() {
        return false;
    }

    public boolean esPerdida() {
        return false;
    }
}