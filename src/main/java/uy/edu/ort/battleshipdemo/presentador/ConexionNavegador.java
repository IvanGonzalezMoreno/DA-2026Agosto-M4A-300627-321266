package uy.edu.ort.battleshipdemo.presentador;

import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Component
@Scope("session")
public class ConexionNavegador {
    private SseEmitter conexionSSE;

    public void conectarSSE() {
        cerrarConexion();
        long timeOut = 30 * 60 * 1000;
        conexionSSE = new SseEmitter(timeOut);
    }

    public void cerrarConexion() {
        try {
            if (conexionSSE != null) {
                conexionSSE.complete();
            }
        } catch (Exception e) {

        }
        conexionSSE = null;
    }

    public SseEmitter getConexionSSE() {
        return conexionSSE;
    }

    public boolean estaConectado() {
        return conexionSSE != null;
    }

    public void enviarJSON(Object informacion) {
        if (conexionSSE == null)
            return;
        try {
            conexionSSE.send(SseEmitter.event().data(informacion, MediaType.APPLICATION_JSON));
        } catch (Throwable e) {
            cerrarConexion();
        }
    }
}