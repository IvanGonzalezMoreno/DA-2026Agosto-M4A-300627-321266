package uy.edu.ort.battleshipdemo.dominio;

public abstract class TacticaDeJuego {
    private final String nombre;

    protected TacticaDeJuego(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}