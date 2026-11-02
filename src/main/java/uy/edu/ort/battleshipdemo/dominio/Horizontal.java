package uy.edu.ort.battleshipdemo.dominio;

public class Horizontal extends Orientacion {
    @Override
    public int[] posicion(int fila, int columna, int i) {
        return new int[] { fila, columna + i };
    }
}