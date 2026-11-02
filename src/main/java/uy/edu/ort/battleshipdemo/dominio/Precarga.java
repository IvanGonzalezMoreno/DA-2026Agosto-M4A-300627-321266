package uy.edu.ort.battleshipdemo.dominio;

import java.util.List;

public class Precarga {

    public static void cargar(Sistema sistema) {
        cargarTiposBarco(sistema);
        cargarTacticas(sistema);
        cargarBatallas(sistema);
    }

    private static void cargarTiposBarco(Sistema s) {
        s.agregarTipoBarco(new TipoBarco("Portaaviones", 5));
        s.agregarTipoBarco(new TipoBarco("Acorazado", 4));
        s.agregarTipoBarco(new TipoBarco("Crucero", 3));
        s.agregarTipoBarco(new TipoBarco("Submarino", 2));
        s.agregarTipoBarco(new TipoBarco("Destructor", 1));
    }

    private static void cargarTacticas(Sistema s) {
        s.agregarTactica(new Secuencial());
        s.agregarTactica(new Espiral());
        s.agregarTactica(new CazaYAtaque());
    }

    private static void cargarBatallas(Sistema s) {
        s.agregarBatalla(nueva(s, "Bahía del Trueno", "Secuencial"));
        s.agregarBatalla(enCombate(nuevaConFlota(s, "Islas Lejanas", "Espiral")));
        s.agregarBatalla(ganada(nuevaConFlota(s, "Mar de Cristal", "Caza y ataque")));
        s.agregarBatalla(perdida(nuevaConFlota(s, "Paso de las Sombras", "Secuencial")));
    }

    private static Batalla nueva(Sistema s, String lugar, String tactica) {
        Batalla b = new Batalla(lugar, s.getTactica(tactica), 10, 10);
        b.configurarFlota(s.getTipoBarco("Acorazado"), 1);
        b.configurarFlota(s.getTipoBarco("Crucero"), 2);
        b.configurarFlota(s.getTipoBarco("Destructor"), 3);
        return b;
    }

    private static Batalla nuevaConFlota(Sistema s, String lugar, String tactica) {
        Batalla b = nueva(s, lugar, tactica);
        Orientacion h = new Horizontal(), v = new Vertical();
        TipoBarco acorazado = s.getTipoBarco("Acorazado"), crucero = s.getTipoBarco("Crucero");
        TipoBarco destructor = s.getTipoBarco("Destructor");
        JugadorHumano j = b.getHumano();
        j.ubicarBarco(acorazado, h, 0, 0);
        j.ubicarBarco(crucero, v, 2, 0);
        j.ubicarBarco(crucero, h, 2, 5);
        j.ubicarBarco(destructor, h, 6, 2);
        j.ubicarBarco(destructor, h, 8, 6);
        j.ubicarBarco(destructor, h, 5, 9);
        b.ubicarFlotaEnemiga();
        b.comenzar();
        return b;
    }

    private static Batalla enCombate(Batalla b) {
        dispararHumano(b, b.getMaquina().getOceano().celdas(true).subList(0, 2));
        dispararHumano(b, b.getMaquina().getOceano().celdas(false).subList(0, 4));
        dispararMaquina(b, b.getHumano().getOceano().celdas(true).subList(0, 2));
        dispararMaquina(b, b.getHumano().getOceano().celdas(false).subList(0, 4));
        return b;
    }

    private static Batalla ganada(Batalla b) {
        dispararMaquina(b, b.getHumano().getOceano().celdas(false).subList(0, 5));
        dispararHumano(b, b.getMaquina().getOceano().celdas(true));
        return b;
    }

    private static Batalla perdida(Batalla b) {
        dispararHumano(b, b.getMaquina().getOceano().celdas(true).subList(0, 3));
        dispararHumano(b, b.getMaquina().getOceano().celdas(false).subList(0, 4));
        dispararMaquina(b, b.getHumano().getOceano().celdas(true));
        return b;
    }

    private static void dispararHumano(Batalla b, List<Celda> celdas) {
        celdas.forEach(c -> b.dispararHumano(c.getFila(), c.getColumna()));
    }

    private static void dispararMaquina(Batalla b, List<Celda> celdas) {
        celdas.forEach(c -> b.dispararMaquina(c.getFila(), c.getColumna()));
    }
}