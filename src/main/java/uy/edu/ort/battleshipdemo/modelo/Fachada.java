package uy.edu.ort.battleshipdemo.modelo;

import java.util.List;
import uy.edu.ort.battleshipdemo.observador.Observable;

public class Fachada extends Observable {

    public enum Eventos {
        cambioListaBatallas, cambioBatalla
    }

    private static Fachada instancia;
    private final Sistema sistema = new Sistema();

    private Fachada() {

    }

    public static synchronized Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    public void agregarTipoBarco(TipoBarco tipo) {
        sistema.agregarTipoBarco(tipo);
    }

    public void agregarTactica(TacticaDeJuego tactica) {
        sistema.agregarTactica(tactica);
    }

    protected void agregarBatalla(Batalla batalla) throws BatallaException {
        sistema.agregarBatalla(batalla);
    }

    public Batalla crearBatalla(String lugar, int posTactica, int horizontales, int verticales,
            List<Integer> cantidades) throws BatallaException {
        return sistema.crearBatalla(lugar, posTactica, horizontales, verticales, cantidades);
    }

    public Batalla getBatalla(int id) throws BatallaException {
        return sistema.getBatalla(id);
    }

    public TipoBarco getTipoBarco(String nombre) throws BatallaException {
        return sistema.getTipoBarco(nombre);
    }

    public TacticaDeJuego getTactica(String nombre) throws BatallaException {
        return sistema.getTactica(nombre);
    }

    public List<TipoBarco> getTiposBarco() {
        return sistema.getTiposBarco();
    }

    public List<TacticaDeJuego> getTacticas() throws BatallaException {
        return sistema.getTacticas();
    }

    public List<Batalla> getBatallas() {
        return sistema.getBatallas();
    }

    public int getTotalGanadas() {
        return sistema.getTotalGanadas();
    }

    public int getTotalPerdidas() {
        return sistema.getTotalPerdidas();
    }

    public int getPromedioGanadas() {
        return sistema.getPromedioGanadas();
    }
}