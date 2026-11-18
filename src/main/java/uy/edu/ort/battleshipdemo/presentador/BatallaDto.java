package uy.edu.ort.battleshipdemo.presentador;

import uy.edu.ort.battleshipdemo.modelo.Batalla;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

@Getter
public class BatallaDto {
    private final int id;
    private final String lugar;
    private final String dimensiones;
    private final String estado;
    private final String vidaPropia;
    private final String vidaEnemiga;
    private final String urlEntrada;

    public BatallaDto(Batalla b) {
        this.id = b.getId();
        this.lugar = b.getLugar();
        this.dimensiones = b.getAncho() + " x " + b.getAlto();
        this.estado = b.getEstado().getNombre();
        this.vidaPropia = b.getVidaPropia() + " / " + b.getTamanioTotalFlota();
        this.vidaEnemiga = b.getVidaEnemiga() + " / " + b.getTamanioTotalFlota();
        if (b.estaEnPreparacion()) {
            this.urlEntrada = "/preparacion.html?id=" + b.getId();
        } else {
            this.urlEntrada = "/batalla.html?id=" + b.getId();
        }
    }

    public static List<BatallaDto> listaDtos(List<Batalla> batallas) {
        List<BatallaDto> dtos = new ArrayList<>();
        for (Batalla b : batallas) {
            dtos.add(new BatallaDto(b));
        }
        return dtos;
    }
}