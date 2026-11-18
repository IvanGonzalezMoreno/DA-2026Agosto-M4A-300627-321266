package uy.edu.ort.battleshipdemo.modelo;

public class Ganada extends EstadoBatalla {
    public Ganada(Batalla batalla) {
        super("Ganada", batalla);
    }

    @Override
    public boolean esGanada() {
        return true;
    }

    @Override
    public void ubicarBarco(Orientacion orientacion, int fila, int columna) throws BatallaException {
        throw new BatallaException("La batalla ya no está en preparación");
    }

    @Override
    public void iniciarCombate() {

    }

    @Override
    public Disparo dispararHumano(int fila, int columna) throws BatallaException {
        throw new BatallaException("La batalla ya terminó");
    }

    @Override
    public Disparo dispararMaquina(int fila, int columna) throws BatallaException {
        throw new BatallaException("La batalla ya terminó");
    }

    @Override
    public void jugarRonda(int rondaEsperada, int fila, int columna) throws BatallaException {
        throw new BatallaException("La batalla ya terminó");
    }
}