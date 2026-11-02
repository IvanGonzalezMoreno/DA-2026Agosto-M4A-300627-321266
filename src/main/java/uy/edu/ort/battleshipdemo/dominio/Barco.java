package uy.edu.ort.battleshipdemo.dominio;

import java.util.List;

public class Barco {
    private final TipoBarco tipo;
    private final List<Celda> celdas;
    private int impactos;

    public Barco(TipoBarco tipo, List<Celda> celdas) {
        this.tipo = tipo;
        this.celdas = celdas;
    }

    public TipoBarco getTipo() { return tipo; }
    public int getTamanio() { return tipo.getTamanio(); }
    public int getPartesSanas() { return celdas.size() - impactos; }
    public boolean estaHundido() { return impactos == celdas.size(); }
}