package uy.edu.ort.battleshipdemo.presentador;

import lombok.Data;

@Data
public class TotalesDto {
    private int ganadas;
    private int perdidas;
    private int exito;
    private int total;

    public TotalesDto(int ganadas, int perdidas, int exito, int total) {
        this.ganadas = ganadas;
        this.perdidas = perdidas;
        this.exito = exito;
        this.total = total;
    }
}