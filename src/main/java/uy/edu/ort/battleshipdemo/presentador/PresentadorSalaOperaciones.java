package uy.edu.ort.battleshipdemo.presentador;

import uy.edu.ort.battleshipdemo.presentador.Command;
import uy.edu.ort.battleshipdemo.presentador.Commands;
import uy.edu.ort.battleshipdemo.modelo.Fachada;
import uy.edu.ort.battleshipdemo.observador.Observable;
import uy.edu.ort.battleshipdemo.observador.Observador;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/salaOperaciones")
@SessionScope
public class PresentadorSalaOperaciones implements Observador {
    private final ConexionNavegador navegador;

    public PresentadorSalaOperaciones(ConexionNavegador navegador) {
        this.navegador = navegador;
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        navegador.conectarSSE();
        Fachada.getInstancia().agregarObservador(this);
        return navegador.getConexionSSE();
    }

    @PostMapping("/inicio")
    public Commands inicio() {
        return estadoActual();
    }

    @PostMapping("/cierre")
    public void cierre() {
        Fachada.getInstancia().quitarObservador(this);
        navegador.cerrarConexion();
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (!navegador.estaConectado()) {
            Fachada.getInstancia().quitarObservador(this);
            return;
        }
        navegador.enviarJSON(estadoActual());
    }

    private Commands estadoActual() {
        return Commands.create(totales(), batallas());
    }

    private Command totales() {
        Fachada f = Fachada.getInstancia();
        Map<String, Integer> totales = new LinkedHashMap<>();
        totales.put("ganadas", f.getTotalGanadas());
        totales.put("perdidas", f.getTotalPerdidas());
        totales.put("exito", f.getPromedioGanadas());
        totales.put("total", f.getBatallas().size());
        return new Command("totales", totales);
    }

    private Command batallas() {
        return new Command("batallas", BatallaDto.listaDtos(Fachada.getInstancia().getBatallas()));
    }
}
