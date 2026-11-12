package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Jugador {
    private final Oceano oceano;
    private final Flota flota = new Flota();
    private final List<Barco> bajas = new ArrayList<>();

    protected Jugador(Oceano oceano) {
        this.oceano = oceano;
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Flota getFlota() {
        return flota;
    }

    public List<Barco> getBajas() {
        return List.copyOf(bajas);
    }

    public void agregarBaja(Barco barco) {
        bajas.add(barco);
    }

    public Barco ubicarBarco(TipoBarco tipo, Orientacion orientacion, int fila, int columna) throws BatallaException {
        Barco barco = oceano.ubicar(tipo, orientacion, fila, columna);
        flota.agregar(barco);
        return barco;
    }

    public void ubicarAleatorio(TipoBarco tipo) throws BatallaException {
        flota.agregar(oceano.ubicarAleatorio(tipo));
    }

    public Disparo recibirDisparo(int fila, int columna) throws BatallaException {
        return oceano.getCelda(fila, columna).recibirDisparo();
    }
}