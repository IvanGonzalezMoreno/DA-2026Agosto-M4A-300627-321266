package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;
import uy.edu.ort.battleshipdemo.observador.Observable;

public class Batalla extends Observable {
    private final String lugar;
    private final int ancho;
    private final int alto;
    private final List<TipoBarco> flotaConfigurada = new ArrayList<>();
    private final JugadorHumano humano;
    private final JugadorMaquina maquina;
    private EstadoBatalla estado;
    private int id;
    private int ronda = 1;

    public static final int CANTIDAD_MAXIMA_POR_TIPO = 6;
    public static final double DENSIDAD_MAXIMA = 0.25;

    public enum Eventos {
        cambioBatalla
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Batalla(String lugar, TacticaDeJuego tactica, int ancho, int alto) throws BatallaException {
        this.lugar = lugar;
        this.ancho = ancho;
        this.alto = alto;
        this.humano = new JugadorHumano(new Oceano(ancho, alto));
        this.maquina = new JugadorMaquina(new Oceano(ancho, alto), tactica);
        this.estado = new EnPreparacion(this);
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

    public int getRonda() {
        return ronda;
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

    public void configurarFlota(TipoBarco tipo, int cantidad) throws BatallaException {

        if (cantidad < 0 || cantidad > CANTIDAD_MAXIMA_POR_TIPO) {
            throw new BatallaException("La cantidad de " + tipo.getNombre()
                    + " debe estar entre 0 y " + CANTIDAD_MAXIMA_POR_TIPO);
        }

        for (int i = 0; i < cantidad; i++) {
            agregarOrdenado(tipo);
        }
    }

    public List<TipoBarco> barcosAUbicar() {
        return new ArrayList<>(flotaConfigurada);
    }

    public List<TipoBarco> barcosPorUbicar() {
        List<TipoBarco> todos = barcosAUbicar();
        List<TipoBarco> faltantes = new ArrayList<>();
        for (int i = humano.getFlota().getCantidad(); i < todos.size(); i++) {
            faltantes.add(todos.get(i));
        }
        return faltantes;
    }

    public boolean estaPreparada() {
        return barcosPorUbicar().isEmpty();
    }

    private void agregarOrdenado(TipoBarco tipo) {
        int pos = 0;
        while (pos < flotaConfigurada.size()
                && flotaConfigurada.get(pos).getTamanio() >= tipo.getTamanio()) {
            pos++;
        }
        flotaConfigurada.add(pos, tipo);
    }

    public void validarFlota() throws BatallaException {
        if (flotaConfigurada.isEmpty()) {
            throw new BatallaException("Debe ingresar al menos un barco");
        }
        int celdas = ancho * alto;
        if ((double) getTamanioTotalFlota() / celdas >= DENSIDAD_MAXIMA) {
            throw new BatallaException("La flota no entra en el océano: ocupa " + getTamanioTotalFlota()
                    + " de " + celdas + " celdas y no puede llegar al 25%");
        }
    }

    public void iniciarCombate() throws BatallaException {
        estado.iniciarCombate();
    }

    public Disparo dispararHumano(int fila, int columna) throws BatallaException {
        return estado.dispararHumano(fila, columna);
    }

    public Disparo dispararMaquina(int fila, int columna) throws BatallaException {
        return estado.dispararMaquina(fila, columna);
    }

    public synchronized void jugarRonda(int rondaEsperada, int fila, int columna) throws BatallaException {
        estado.jugarRonda(rondaEsperada, fila, columna);
    }

    public boolean estaEnPreparacion() {
        return estado.esEnPreparacion();
    }

    public boolean estaGanada() {
        return estado.esGanada();
    }

    public boolean estaPerdida() {
        return estado.esPerdida();
    }

    public int getTamanioTotalFlota() {
        int total = 0;
        for (TipoBarco tipo : flotaConfigurada) {
            total += tipo.getTamanio();
        }
        return total;
    }

    public int getVidaPropia() {
        return getTamanioTotalFlota() - humano.getFlota().getImpactos();
    }

    public int getVidaEnemiga() {
        return getTamanioTotalFlota() - maquina.getFlota().getImpactos();
    }

    public List<Celda> getCeldasEnemigasOcultas() {
        List<Celda> r = new ArrayList<>();
        if (estaPerdida()) {
            for (Celda celda : maquina.getOceano().celdas(true)) {
                if (!celda.isDisparada()) {
                    r.add(celda);
                }
            }
        }
        return r;
    }

    public List<Celda> getCeldasPropiasOcupadas() {
        return humano.getOceano().celdas(true);
    }

    public void ubicarBarco(Orientacion orientacion, int fila, int columna) throws BatallaException {
        estado.ubicarBarco(orientacion, fila, columna);
    }

    protected void ejecutarUbicarBarco(Orientacion orientacion, int fila, int columna)
            throws BatallaException {
        if (estaPreparada()) {
            throw new BatallaException("Ya posicionó todos sus barcos");
        }
        humano.ubicarBarco(barcosPorUbicar().get(0), orientacion, fila, columna);
        avisarCambio();
    }

    protected void ejecutarIniciarCombate() throws BatallaException {
        if (!estaPreparada()) {
            throw new BatallaException("Debe posicionar todos sus barcos primero");
        }
        for (TipoBarco tipo : barcosAUbicar()) {
            maquina.ubicarAleatorio(tipo);
        }
        setEstado(new EnCombate(this));
        avisarCambio();
    }

    protected Disparo ejecutarDisparoHumano(int fila, int columna) throws BatallaException {
        Disparo d = maquina.recibirDisparo(fila, columna);
        d.registrar(humano);
        if (maquina.getFlota().estaHundida()) {
            setEstado(new Ganada(this));
        }
        return d;
    }

    protected Disparo ejecutarDisparoMaquina(int fila, int columna) throws BatallaException {
        Disparo d = humano.recibirDisparo(fila, columna);
        d.registrar(maquina);
        if (humano.getFlota().estaHundida()) {
            setEstado(new Perdida(this));
        } else {
            ronda++;
        }
        return d;
    }

    protected void ejecutarRonda(int rondaEsperada, int fila, int columna) throws BatallaException {
        if (rondaEsperada != ronda) {
            throw new BatallaException("Otro jugador ya disparó en esta ronda");
        }
        ejecutarDisparoHumano(fila, columna);
        if (!estaGanada()) {
            Celda celda = maquina.elegirCelda(humano.getOceano());
            ejecutarDisparoMaquina(celda.getFila(), celda.getColumna());
        }
        avisarCambio();
    }

    protected void setEstado(EstadoBatalla nuevo) {
        estado = nuevo;
        avisarCambio();
    }

    private void avisarCambio() {
        notificar(Eventos.cambioBatalla);
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioBatalla);
    }
}