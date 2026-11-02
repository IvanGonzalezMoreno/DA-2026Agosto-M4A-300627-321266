package uy.edu.ort.battleshipdemo.dominio;

import java.util.List;

public class Oceano {
    private final int ancho;
    private final int alto;
    private final Celda[][] celdas;

    public Oceano(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
        celdas = new Celda[alto][ancho];
        for (int f = 0; f < alto; f++) {
            for (int c = 0; c < ancho; c++) {
                celdas[f][c] = new Celda(f, c);
            }
        }
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public List<Celda> celdas(boolean b) {
        throw new UnsupportedOperationException("Unimplemented method 'celdas'");
    }
}