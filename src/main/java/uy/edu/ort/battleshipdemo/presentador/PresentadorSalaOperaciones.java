package uy.edu.ort.battleshipdemo.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import uy.edu.ort.battleshipdemo.modelo.Fachada;
import uy.edu.ort.battleshipdemo.observador.Observable;
import uy.edu.ort.battleshipdemo.observador.Observador;

@RestController
@RequestMapping("/salaOperaciones")
@SessionScope
public class PresentadorSalaOperaciones implements Observador {
    private final Fachada fachada;
    private final ConexionNavegador navegador;

    public PresentadorSalaOperaciones(Fachada fachada, ConexionNavegador navegador) {
        this.fachada = fachada;
        this.navegador = navegador;
    }

    @PostMapping("/inicio")
    public Commands inicio() {
        fachada.agregarObservador(this);
        return Commands.create(totales(), batallas());
    }

    @PostMapping("/fin")
    public void fin() {
        fachada.quitarObservador(this);
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Fachada.Eventos.cambioListaBatallas) || evento.equals(Fachada.Eventos.cambioBatalla)) {
            navegador.enviarJSON(Commands.create(totales(), batallas()));
        }
    }

    private Command totales() {
        TotalesDto totales = new TotalesDto(fachada.getTotalGanadas(), fachada.getTotalPerdidas(),
                fachada.getPromedioGanadas(), fachada.getBatallas().size());
        return new Command("totales", totales);
    }

    private Command batallas() {
        return new Command("batallas", BatallaDto.listaDtos(fachada.getBatallas()));
    }
}
