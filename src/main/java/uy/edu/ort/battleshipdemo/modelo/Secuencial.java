package uy.edu.ort.battleshipdemo.modelo;

public class Secuencial extends TacticaDeJuego {
    public Secuencial() {
        super("Secuencial");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        return oceanoEnemigo.celdasSinDisparar().get(0);
    }
}