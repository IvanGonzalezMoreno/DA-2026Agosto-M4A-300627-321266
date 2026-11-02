package uy.edu.ort.battleshipdemo.dominio;

import java.util.List;

public abstract class Orientacion {
    public abstract int[] posicion(int fila, int columna, int i);

    public static List<Orientacion> todas() {
        return List.of(new Horizontal(), new Vertical());
    }
}