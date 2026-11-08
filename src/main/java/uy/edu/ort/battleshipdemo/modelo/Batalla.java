package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;
import uy.edu.ort.battleshipdemo.observador.Observable;
import uy.edu.ort.battleshipdemo.observador.Observador;

public class Batalla extends Observable {
    private final String lugar;
    private final int ancho;
    private final int alto;
    private final List<TipoBarco> flotaConfigurada = new ArrayList<>();
    private final JugadorHumano humano;
    private final JugadorMaquina maquina;
    private EstadoBatalla estado = new EnPreparacion();
    private int id;

    public enum Eventos {
        cambioBatalla
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public void configurarFlota(TipoBarco tipo, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            agregarOrdenado(tipo);
        }
    }

    public List<TipoBarco> barcosAUbicar() {
        return new ArrayList<>(flotaConfigurada);
    }

    private void agregarOrdenado(TipoBarco tipo) {
        int pos = 0;
        while (pos < flotaConfigurada.size()
                && flotaConfigurada.get(pos).getTamanio() >= tipo.getTamanio()) {
            pos++;
        }
        flotaConfigurada.add(pos, tipo);
    }

    public void ubicarFlotaEnemiga() {
        barcosAUbicar().forEach(maquina::ubicarAleatorio);
    }

    public void comenzar() {
        estado = new EnCombate();
        notificar(Eventos.cambioBatalla);
    }

    public Disparo dispararHumano(int fila, int columna) {
        Disparo d = maquina.recibirDisparo(fila, columna);
        d.registrar(humano);
        if (maquina.getFlota().estaHundida()) {
            estado = new Ganada();
        }
        notificar(Eventos.cambioBatalla);
        return d;
    }

    public Disparo dispararMaquina(int fila, int columna) {
        Disparo d = humano.recibirDisparo(fila, columna);
        d.registrar(maquina);
        if (humano.getFlota().estaHundida()) {
            estado = new Perdida();
        }
        notificar(Eventos.cambioBatalla);
        return d;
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
}