package uy.edu.ort.battleshipdemo.presentador;

import lombok.Data;

@Data
public class LimitesDto {
    private int minCeldas;
    private int maxCeldas;
    private int maxCantidad;

    public LimitesDto(int minCeldas, int maxCeldas, int maxCantidad) {
        this.minCeldas = minCeldas;
        this.maxCeldas = maxCeldas;
        this.maxCantidad = maxCantidad;
    }
}