package uy.edu.ort.battleshipdemo.modelo;

public class JugadorMaquina extends Jugador {
    private final TacticaDeJuego tactica;

    public JugadorMaquina(Oceano oceano, TacticaDeJuego tactica) {
        super(oceano);
        this.tactica = tactica;
    }

    public TacticaDeJuego getTactica() {
        return tactica;
    }

    public Celda elegirCelda(Oceano oceanoEnemigo) {
        return tactica.elegirCelda(oceanoEnemigo);
    }
}