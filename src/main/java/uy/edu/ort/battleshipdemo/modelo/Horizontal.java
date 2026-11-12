package uy.edu.ort.battleshipdemo.modelo;

public class Horizontal extends Orientacion {
    @Override
    public int[] posicion(int fila, int columna, int i) {
        return new int[] { fila, columna + i };
    }

    @Override
    public String getNombre() {
        return "Horizontal";
    }
}