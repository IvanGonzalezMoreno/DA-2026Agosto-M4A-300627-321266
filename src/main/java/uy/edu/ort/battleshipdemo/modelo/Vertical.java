package uy.edu.ort.battleshipdemo.modelo;

public class Vertical extends Orientacion {
    @Override
    public int[] posicion(int fila, int columna, int i) {
        return new int[] { fila + i, columna };
    }

    @Override
    public String getNombre() {
        return "Vertical";
    }
}