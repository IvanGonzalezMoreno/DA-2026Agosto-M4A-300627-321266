package uy.edu.ort.battleshipdemo.dominio;

import java.util.ArrayList;
import java.util.List;

public class Flota {
    private final List<Barco> barcos = new ArrayList<>();

    public void agregar(Barco barco) {
        barcos.add(barco);
    }
}