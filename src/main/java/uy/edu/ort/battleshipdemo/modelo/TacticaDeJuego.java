package uy.edu.ort.battleshipdemo.modelo;

public abstract class TacticaDeJuego {
    private final String nombre;

    protected TacticaDeJuego(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract Celda elegirCelda(Oceano oceanoEnemigo);
}