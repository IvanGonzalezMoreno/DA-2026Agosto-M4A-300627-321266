package uy.edu.ort.battleshipdemo.modelo;

import java.util.List;

public class Precarga {

    public static void cargar() {
        Fachada fachada = Fachada.getInstancia();
        try {
            cargarTiposBarco(fachada);
            cargarTacticas(fachada);
            cargarBatallas(fachada);
        } catch (BatallaException e) {
            throw new IllegalStateException("Error en la precarga: " + e.getMessage());
        }
    }

    private static void cargarTiposBarco(Fachada f) {
        f.agregarTipoBarco(new TipoBarco("Portaaviones", 5));
        f.agregarTipoBarco(new TipoBarco("Acorazado", 4));
        f.agregarTipoBarco(new TipoBarco("Crucero", 3));
        f.agregarTipoBarco(new TipoBarco("Submarino", 2));
        f.agregarTipoBarco(new TipoBarco("Destructor", 1));
    }

    private static void cargarTacticas(Fachada f) {
        f.agregarTactica(new Secuencial());
        f.agregarTactica(new Espiral());
        f.agregarTactica(new CazaYAtaque());
    }

    private static void cargarBatallas(Fachada f) throws BatallaException {
        f.agregarBatalla(nueva(f, "Bahía del Trueno", "Secuencial"));
        f.agregarBatalla(enCombate(nuevaConFlota(f, "Islas Lejanas", "Espiral")));
        f.agregarBatalla(ganada(nuevaConFlota(f, "Mar de Cristal", "Caza y ataque")));
        f.agregarBatalla(perdida(nuevaConFlota(f, "Paso de las Sombras", "Secuencial")));
    }

    private static Batalla nueva(Fachada f, String lugar, String tactica) throws BatallaException {
        Batalla b = new Batalla(lugar, f.getTactica(tactica), 10, 10);
        b.configurarFlota(f.getTipoBarco("Acorazado"), 1);
        b.configurarFlota(f.getTipoBarco("Crucero"), 2);
        b.configurarFlota(f.getTipoBarco("Destructor"), 3);
        return b;
    }

    private static Batalla nuevaConFlota(Fachada f, String lugar, String tactica) throws BatallaException {
        Batalla b = nueva(f, lugar, tactica);
        Orientacion h = new Horizontal();
        Orientacion v = new Vertical();
        b.ubicarBarco(h, 0, 0);
        b.ubicarBarco(v, 2, 0);
        b.ubicarBarco(h, 2, 5);
        b.ubicarBarco(h, 6, 2);
        b.ubicarBarco(h, 8, 6);
        b.ubicarBarco(h, 5, 9);
        b.iniciarCombate();
        return b;
    }

    private static Batalla enCombate(Batalla b) throws BatallaException {
        dispararHumano(b, b.getMaquina().getOceano().celdas(true).subList(0, 2));
        dispararHumano(b, b.getMaquina().getOceano().celdas(false).subList(0, 4));
        dispararMaquina(b, b.getHumano().getOceano().celdas(true).subList(0, 2));
        dispararMaquina(b, b.getHumano().getOceano().celdas(false).subList(0, 4));
        return b;
    }

    private static Batalla ganada(Batalla b) throws BatallaException {
        dispararMaquina(b, b.getHumano().getOceano().celdas(false).subList(0, 5));
        dispararHumano(b, b.getMaquina().getOceano().celdas(true));
        return b;
    }

    private static Batalla perdida(Batalla b) throws BatallaException {
        dispararHumano(b, b.getMaquina().getOceano().celdas(true).subList(0, 3));
        dispararHumano(b, b.getMaquina().getOceano().celdas(false).subList(0, 4));
        dispararMaquina(b, b.getHumano().getOceano().celdas(true));
        return b;
    }

    private static void dispararHumano(Batalla b, List<Celda> celdas) throws BatallaException {
        for (Celda c : celdas) {
            b.dispararHumano(c.getFila(), c.getColumna());
        }
    }

    private static void dispararMaquina(Batalla b, List<Celda> celdas) throws BatallaException {
        for (Celda c : celdas) {
            b.dispararMaquina(c.getFila(), c.getColumna());
        }
    }
}