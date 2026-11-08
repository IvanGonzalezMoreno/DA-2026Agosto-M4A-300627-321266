package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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

    private boolean dentro(int f, int c) {
        return f >= 0 && f < alto && c >= 0 && c < ancho;
    }

    public Celda getCelda(int f, int c) {
        if (!dentro(f, c)) 
            throw new BatallaException("Coordenada fuera del océano");
        return celdas[f][c];
    }

    public Barco ubicar(TipoBarco tipo, Orientacion orientacion, int fila, int columna) {
        List<Celda> destino = celdasDestino(tipo, orientacion, fila, columna);
        destino.forEach(this::validarLibre);
        Barco barco = new Barco(tipo, destino);
        destino.forEach(c -> c.setBarco(barco));
        return barco;
    }

    public Barco ubicarAleatorio(TipoBarco tipo) {
        Random random = new Random();
        for (int i = 0; i < 1000; i++) {
            Orientacion o = Orientacion.todas().get(random.nextInt(2));
            try {
                return ubicar(tipo, o, random.nextInt(alto), random.nextInt(ancho));
            } catch (BatallaException e) {
                //Se deja vacio, el for vuelva a intentar con otra posicion.
            }
        }
        throw new BatallaException("No se pudo ubicar el barco en el océano");
    }

    public List<Celda> celdas(boolean conBarco) {
        List<Celda> r = new ArrayList<>();
        for (Celda[] fila : celdas)
            for (Celda c : fila)
                if (c.tieneBarco() == conBarco)
                    r.add(c);
        return r;
    }

    private List<Celda> celdasDestino(TipoBarco tipo, Orientacion o, int fila, int columna) {
        List<Celda> r = new ArrayList<>();
        for (int i = 0; i < tipo.getTamanio(); i++) {
            int[] p = o.posicion(fila, columna, i);
            if (!dentro(p[0], p[1]))
                throw new BatallaException("El barco queda fuera del océano");
            r.add(celdas[p[0]][p[1]]);
        }
        return r;
    }

    private void validarLibre(Celda celda) {
        if (celda.tieneBarco())
            throw new BatallaException("El barco colisiona con otro barco");
        for (int df = -1; df <= 1; df++)
            for (int dc = -1; dc <= 1; dc++) {
                int f = celda.getFila() + df, c = celda.getColumna() + dc;
                if (dentro(f, c) && celdas[f][c].tieneBarco())
                    throw new BatallaException("Debe haber una celda de agua entre dos barcos");
            }
    }
}