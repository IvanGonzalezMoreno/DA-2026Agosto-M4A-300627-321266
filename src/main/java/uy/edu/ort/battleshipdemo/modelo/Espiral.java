package uy.edu.ort.battleshipdemo.modelo;

public class Espiral extends TacticaDeJuego {

    private static final int[] DELTA_FILA = { 0, 1, 0, -1 };
    private static final int[] DELTA_COLUMNA = { 1, 0, -1, 0 };

    public Espiral() {
        super("Espiral");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        int fila = (oceanoEnemigo.getAlto() - 1) / 2;
        int columna = (oceanoEnemigo.getAncho() - 1) / 2;
        Celda celda = oceanoEnemigo.celdaEn(fila, columna);
        if (!estaDisparada(celda)) {
            return celda;
        }
        int direccion = 0;
        int ladoMaximo = 2 * Math.max(oceanoEnemigo.getAlto(), oceanoEnemigo.getAncho()) + 2;
        for (int largo = 1; largo <= ladoMaximo; largo++) {
            for (int tramo = 0; tramo < 2; tramo++) {
                for (int paso = 0; paso < largo; paso++) {
                    fila += DELTA_FILA[direccion];
                    columna += DELTA_COLUMNA[direccion];
                    celda = oceanoEnemigo.celdaEn(fila, columna);
                    if (!estaDisparada(celda)) {
                        return celda;
                    }
                }
                direccion = (direccion + 1) % 4;
            }
        }
        return oceanoEnemigo.celdasSinDisparar().get(0);
    }

    private boolean estaDisparada(Celda celda) {
        return celda == null || celda.isDisparada();
    }
}