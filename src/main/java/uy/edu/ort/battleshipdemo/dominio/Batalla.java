package uy.edu.ort.battleshipdemo.dominio;

public class Batalla {
    private final String lugar;
    private final int ancho;
    private final int alto;
    private final JugadorHumano humano;
    private final JugadorMaquina maquina;
    private EstadoBatalla estado = new EnPreparacion();

    public Batalla(String lugar, TacticaDeJuego tactica, int ancho, int alto) {
        this.lugar = lugar;
        this.ancho = ancho;
        this.alto = alto;
        this.humano = new JugadorHumano(new Oceano(ancho, alto));
        this.maquina = new JugadorMaquina(new Oceano(ancho, alto), tactica);
    }

    public String getLugar() {
        return lugar;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public EstadoBatalla getEstado() {
        return estado;
    }

    public JugadorHumano getHumano() {
        return humano;
    }

    public JugadorMaquina getMaquina() {
        return maquina;
    }

    public void configurarFlota(TipoBarco tipoBarco, int i) {
        throw new UnsupportedOperationException("Unimplemented method 'configurarFlota'");
    }

    public void ubicarFlotaEnemiga() {
        throw new UnsupportedOperationException("Unimplemented method 'ubicarFlotaEnemiga'");
    }

    public void comenzar() {
        throw new UnsupportedOperationException("Unimplemented method 'comenzar'");
    }

    public Object dispararHumano(int fila, int columna) {
        throw new UnsupportedOperationException("Unimplemented method 'dispararHumano'");
    }

    public Object dispararMaquina(int fila, int columna) {
        throw new UnsupportedOperationException("Unimplemented method 'dispararMaquina'");
    }
}