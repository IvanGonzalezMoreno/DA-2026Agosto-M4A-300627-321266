package uy.edu.ort.battleshipdemo.modelo;

import java.util.List;
import java.util.Random;

public class CazaYAtaque extends TacticaDeJuego {

    private static final int[] DELTA_FILA = { 0, 1, 0, -1 };
    private static final int[] DELTA_COLUMNA = { 1, 0, -1, 0 };

    public CazaYAtaque() {
        super("Caza y ataque");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        List<Celda> impactos = celdasImpactadasSinHundir(oceanoEnemigo);
        Celda celda = continuarLinea(oceanoEnemigo, impactos);
        if (celda == null) {
            celda = adyacente(oceanoEnemigo, impactos);
        }
        if (celda == null) {
            celda = celdaAleatoria(oceanoEnemigo);
        }
        return celda;
    }

    private List<Celda> celdasImpactadasSinHundir(Oceano oceano) {
        List<Celda> r = new java.util.ArrayList<>();
        for (Celda c : oceano.todasLasCeldas()) {
            if (c.esImpactoSinHundir()) {
                r.add(c);
            }
        }
        return r;
    }

    private Celda continuarLinea(Oceano oceano, List<Celda> impactos) {
        for (Celda impacto : impactos) {
            for (int d = 0; d < 4; d++) {
                Celda atras = oceano.celdaEn(impacto.getFila() - DELTA_FILA[d],
                        impacto.getColumna() - DELTA_COLUMNA[d]);
                Celda adelante = oceano.celdaEn(impacto.getFila() + DELTA_FILA[d],
                        impacto.getColumna() + DELTA_COLUMNA[d]);
                if (atras != null && atras.esImpactoSinHundir()
                        && adelante != null && !adelante.isDisparada()) {
                    return adelante;
                }
            }
        }
        return null;
    }

    private Celda adyacente(Oceano oceano, List<Celda> impactos) {
        for (Celda impacto : impactos) {
            for (int d = 0; d < 4; d++) {
                Celda vecina = oceano.celdaEn(impacto.getFila() + DELTA_FILA[d],
                        impacto.getColumna() + DELTA_COLUMNA[d]);
                if (vecina != null && !vecina.isDisparada()) {
                    return vecina;
                }
            }
        }
        return null;
    }

    private Celda celdaAleatoria(Oceano oceano) {
        List<Celda> posibles = oceano.celdasSinDisparar();
        return posibles.get(new Random().nextInt(posibles.size()));
    }
}