package uy.edu.ort.battleshipdemo.modelo;

public class EnCombate extends EstadoBatalla {
    public EnCombate(Batalla batalla) {
        super("En combate", batalla);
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
        return getBatalla().ejecutarDisparoHumano(fila, columna);
    }

    @Override
    public Disparo dispararMaquina(int fila, int columna) throws BatallaException {
        return getBatalla().ejecutarDisparoMaquina(fila, columna);
    }

    @Override
    public void jugarRonda(int rondaEsperada, int fila, int columna) throws BatallaException {
        getBatalla().ejecutarRonda(rondaEsperada, fila, columna);
    }
}