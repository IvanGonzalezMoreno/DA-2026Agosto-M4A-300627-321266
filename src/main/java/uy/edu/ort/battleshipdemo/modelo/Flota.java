package uy.edu.ort.battleshipdemo.modelo;

import java.util.ArrayList;
import java.util.List;

public class Flota {
    private final List<Barco> barcos = new ArrayList<>();

    public void agregar(Barco barco) {
        barcos.add(barco);
    }

    public int getCantidad() {
        return barcos.size();
    }

    public boolean estaHundida() {
        if (barcos.isEmpty()) {
            return false;
        }
        for (Barco barco : barcos) {
            if (!barco.estaHundido()) {
                return false;
            }
        }
        return true;
    }

    public int getImpactos() {
        int total = 0;
        for (Barco barco : barcos) {
            total += barco.getImpactos();
        }
        return total;
    }
}