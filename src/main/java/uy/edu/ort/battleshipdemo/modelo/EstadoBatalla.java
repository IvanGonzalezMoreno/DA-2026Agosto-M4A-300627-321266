package uy.edu.ort.battleshipdemo.modelo;

public abstract class EstadoBatalla {
    private final String nombre;
    private final Batalla batalla;

    protected EstadoBatalla(String nombre, Batalla batalla) {
        this.nombre = nombre;
        this.batalla = batalla;
    }

    public String getNombre() {
        return nombre;
    }

    protected Batalla getBatalla() {
        return batalla;
    }

    public boolean esEnPreparacion() {
        return false;
    }

    public boolean esGanada() {
        return false;
    }

    public boolean esPerdida() {
        return false;
    }

    public abstract void ubicarBarco(Orientacion orientacion, int fila, int columna) throws BatallaException;

    public abstract void iniciarCombate() throws BatallaException;

    public abstract Disparo dispararHumano(int fila, int columna) throws BatallaException;

    public abstract Disparo dispararMaquina(int fila, int columna) throws BatallaException;

    public abstract void jugarRonda(int rondaEsperada, int fila, int columna) throws BatallaException;
}