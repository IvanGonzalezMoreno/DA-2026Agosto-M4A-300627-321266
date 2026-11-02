package uy.edu.ort.battleshipdemo.dominio;

public abstract class EstadoBatalla {
    private final String nombre;

    protected EstadoBatalla(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}