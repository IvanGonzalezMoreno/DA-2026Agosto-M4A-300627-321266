package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;

public class Flota {
    private final List<Barco> barcos = new ArrayList<>();

    public void agregar(Barco barco) {
        barcos.add(barco);
    }

    public boolean estaHundida() {
        return !barcos.isEmpty() && barcos.stream().allMatch(Barco::estaHundido);
    }

    public int getPartesSanas() {
        return barcos.stream().mapToInt(Barco::getPartesSanas).sum();
    }

    public int getTamanioTotal() {
        return barcos.stream().mapToInt(Barco::getTamanio).sum();
    }

    public int getImpactos() {
        int total = 0;
        for (Barco barco : barcos) {
            total += barco.getImpactos();
        }
        return total;
    }
}