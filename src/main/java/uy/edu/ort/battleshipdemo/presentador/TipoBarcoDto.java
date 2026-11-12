package uy.edu.ort.battleshipdemo.presentador;

import java.util.ArrayList;
import java.util.List;
import uy.edu.ort.battleshipdemo.modelo.TipoBarco;

public class TipoBarcoDto {
    private String nombre;
    private int tamanio;

    public TipoBarcoDto(TipoBarco tipo) {
        nombre = tipo.getNombre();
        tamanio = tipo.getTamanio();
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }

    public static List<TipoBarcoDto> listaDtos(List<TipoBarco> lista) {
        List<TipoBarcoDto> dtos = new ArrayList<>();
        for (TipoBarco tipo : lista) {
            dtos.add(new TipoBarcoDto(tipo));
        }
        return dtos;
    }
}