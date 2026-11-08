package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import uy.edu.ort.battleshipdemo.observador.Observador;
import uy.edu.ort.battleshipdemo.observador.Observable;

public class Sistema extends Observable implements Observador {
    private final List<TipoBarco> tiposBarco = new ArrayList<>();
    private final List<TacticaDeJuego> tacticas = new ArrayList<>();
    private final List<Batalla> batallas = new CopyOnWriteArrayList<>();
    private int ultimoId;

    public enum Eventos {
        cambioListaBatallas, cambioBatalla
    }

    public void agregarTipoBarco(TipoBarco tipo) {
        tiposBarco.add(tipo);
    }

    public void agregarTactica(TacticaDeJuego tactica) {
        tacticas.add(tactica);
    }

    public void agregarBatalla(Batalla batalla) {
        for (Batalla existente : batallas) {
            if (existente.getLugar().equalsIgnoreCase(batalla.getLugar())) {
                throw new BatallaException("No se puede librar más de una batalla en el mismo lugar, cambie de nombre");
            }
        }
        batalla.setId(++ultimoId);
        batalla.agregarObservador(this);
        batallas.add(batalla);
        notificar(Eventos.cambioListaBatallas);
    }

    public TipoBarco getTipoBarco(String nombre) {
        for (TipoBarco tipo : tiposBarco) {
            if (tipo.getNombre().equals(nombre)) {
                return tipo;
            }
        }
        throw new BatallaException("Tipo de barco inexistente: " + nombre);
    }

    public TacticaDeJuego getTactica(String nombre) {
        for (TacticaDeJuego tactica : tacticas) {
            if (tactica.getNombre().equals(nombre)) {
                return tactica;
            }
        }
        throw new BatallaException("Táctica inexistente: " + nombre);
    }

    public List<TipoBarco> getTiposBarco() {
        return List.copyOf(tiposBarco);
    }

    public List<TacticaDeJuego> getTacticas() {
        return List.copyOf(tacticas);
    }

    public List<Batalla> getBatallas() {
        return List.copyOf(batallas);
    }

    public int getTotalGanadas() {
        int total = 0;
        for (Batalla batalla : batallas) {
            if (batalla.estaGanada()) {
                total++;
            }
        }
        return total;
    }

    public int getTotalPerdidas() {
        int total = 0;
        for (Batalla batalla : batallas) {
            if (batalla.estaPerdida()) {
                total++;
            }
        }
        return total;
    }

    public int getPromedioGanadas() {
        if (batallas.isEmpty()) {
            return 0;
        }
        return (int) Math.round(100.0 * getTotalGanadas() / batallas.size());
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        notificar(Eventos.cambioBatalla);
    }
}