package uy.edu.ort.battleshipdemo.presentador;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/sse")
@SessionScope
public class ControladorSSE {
    private final ConexionNavegador navegador;

    public ControladorSSE(ConexionNavegador navegador) {
        this.navegador = navegador;
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        navegador.conectarSSE();
        return navegador.getConexionSSE();
    }
}
