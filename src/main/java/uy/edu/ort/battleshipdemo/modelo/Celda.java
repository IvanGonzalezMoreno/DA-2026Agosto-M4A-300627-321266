package uy.edu.ort.battleshipdemo.modelo;

public class Celda {
    private final int fila;
    private final int columna;
    private Barco barco;
    private boolean disparada;

    public Celda(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isDisparada() {
        return disparada;
    }

    public boolean tieneBarco() {
        return barco != null;
    }

    public boolean esImpactoSinHundir() {
        return disparada && barco != null && !barco.estaHundido();
    }

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public Disparo recibirDisparo() throws BatallaException {
        if (disparada) {
            throw new BatallaException("Ya se disparó a esta celda");
        }

        disparada = true;

        if (barco == null) {
            return new Agua(this);
        }
        return barco.recibirImpacto(this);
    }
}