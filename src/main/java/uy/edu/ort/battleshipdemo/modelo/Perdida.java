package uy.edu.ort.battleshipdemo.modelo;

public class Perdida extends EstadoBatalla {
    public Perdida(Batalla batalla) {
        super("Perdida", batalla);
    }

    @Override
    public boolean esPerdida() {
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