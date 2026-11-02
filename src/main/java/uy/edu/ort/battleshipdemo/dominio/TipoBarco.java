package uy.edu.ort.battleshipdemo.dominio;

public class TipoBarco {
    private final String nombre;
    private final int tamanio;

    public TipoBarco(String nombre, int tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }
}