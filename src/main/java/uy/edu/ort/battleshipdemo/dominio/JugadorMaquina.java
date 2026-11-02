package uy.edu.ort.battleshipdemo.dominio;

public class JugadorMaquina extends Jugador {
    private final TacticaDeJuego tactica;

    public JugadorMaquina(Oceano oceano, TacticaDeJuego tactica) {
        super(oceano);
        this.tactica = tactica;
    }

    public TacticaDeJuego getTactica() {
        return tactica;
    }
}