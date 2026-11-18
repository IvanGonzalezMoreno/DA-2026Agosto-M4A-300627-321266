package uy.edu.ort.battleshipdemo.modelo;

public class EnPreparacion extends EstadoBatalla {
    public EnPreparacion(Batalla batalla) {
        super("En preparación", batalla);
    }

    @Override
    public boolean esEnPreparacion() {
        return true;
    }

    @Override
    public void ubicarBarco(Orientacion orientacion, int fila, int columna) throws BatallaException {
        getBatalla().ejecutarUbicarBarco(orientacion, fila, columna);
    }

    @Override
    public void iniciarCombate() throws BatallaException {
        getBatalla().ejecutarIniciarCombate();
    }

    @Override
    public Disparo dispararHumano(int fila, int columna) throws BatallaException {
        throw new BatallaException("La batalla todavía no comenzó");
    }

    @Override
    public Disparo dispararMaquina(int fila, int columna) throws BatallaException {
        throw new BatallaException("La batalla todavía no comenzó");
    }

    @Override
    public void jugarRonda(int rondaEsperada, int fila, int columna) throws BatallaException {
        throw new BatallaException("La batalla todavía no comenzó");
    }
}