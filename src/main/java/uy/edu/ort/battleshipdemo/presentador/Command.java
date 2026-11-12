package uy.edu.ort.battleshipdemo.presentador;

import lombok.Getter;

public class Command {
    @Getter
    private String id;
    @Getter
    private Object parametro;

    public Command(String id, Object parametro) {
        this.id = id;
        this.parametro = parametro;
    }

    public Command() {
    }
}
