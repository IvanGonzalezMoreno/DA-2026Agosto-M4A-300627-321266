package uy.edu.ort.battleshipdemo.observador;

public interface Observador {
    void actualizar(Object evento, Observable origen);
}