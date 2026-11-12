package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class Sistema {
    private final List<TipoBarco> tiposBarco = new ArrayList<>();
    private final List<TacticaDeJuego> tacticas = new ArrayList<>();
    private final List<Batalla> batallas = new CopyOnWriteArrayList<>();
    private int ultimoId;

    public void agregarTipoBarco(TipoBarco tipo) {
        tiposBarco.add(tipo);
    }

    public void agregarTactica(TacticaDeJuego tactica) {
        tacticas.add(tactica);
    }

    public void agregarBatalla(Batalla batalla) throws BatallaException {
        validarLugarNuevo(batalla.getLugar());
        batalla.setId(++ultimoId);
        batallas.add(batalla);
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallas);
    }

    public Batalla crearBatalla(String lugar, int posTactica, int horizontales, int verticales,
            List<Integer> cantidades) throws BatallaException {

        String nombre;
        if (lugar == null || lugar.isBlank()) {
            nombre = lugarAleatorio();
        } else {
            nombre = lugar.trim();
        }
        validarLugarNuevo(nombre);

        Batalla batalla = new Batalla(nombre, getTacticaPorPosicion(posTactica), horizontales, verticales);
        if (cantidades.size() != tiposBarco.size()) {
            throw new BatallaException("Debe indicar la cantidad de cada tipo de barco");
        }
        for (int i = 0; i < tiposBarco.size(); i++) {
            batalla.configurarFlota(tiposBarco.get(i), cantidades.get(i));
        }
        batalla.validarFlota();
        agregarBatalla(batalla);
        return batalla;
    }

    public Batalla getBatalla(int id) throws BatallaException {
        for (Batalla batalla : batallas) {
            if (batalla.getId() == id) {
                return batalla;
            }
        }
        throw new BatallaException("La batalla no existe");
    }

    public TipoBarco getTipoBarco(String nombre) throws BatallaException {
        for (TipoBarco tipo : tiposBarco) {
            if (tipo.getNombre().equals(nombre)) {
                return tipo;
            }
        }
        throw new BatallaException("Tipo de barco inexistente: " + nombre);
    }

    public TacticaDeJuego getTactica(String nombre) throws BatallaException {
        for (TacticaDeJuego tactica : tacticas) {
            if (tactica.getNombre().equals(nombre)) {
                return tactica;
            }
        }
        throw new BatallaException("Táctica inexistente: " + nombre);
    }

    private TacticaDeJuego getTacticaPorPosicion(int pos) throws BatallaException {
        if (pos < 0 || pos >= tacticas.size()) {
            throw new BatallaException("Debe seleccionar una táctica de juego");
        }
        return tacticas.get(pos);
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

    private void validarLugarNuevo(String lugar) throws BatallaException {
        if (existeLugar(lugar)) {
            throw new BatallaException("No se puede librar más de una batalla en el mismo lugar, cambie de nombre");
        }
    }

    private boolean existeLugar(String lugar) {
        for (Batalla existente : batallas) {
            if (existente.getLugar().equalsIgnoreCase(lugar)) {
                return true;
            }
        }
        return false;
    }

    private String lugarAleatorio() {
        Random random = new Random();
        String lugar;
        do {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append((char) ('A' + random.nextInt(26)));
            }
            lugar = sb.toString();
        } while (existeLugar(lugar));
        return lugar;
    }
}