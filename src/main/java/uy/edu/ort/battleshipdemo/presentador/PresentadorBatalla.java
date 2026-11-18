package uy.edu.ort.battleshipdemo.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;
import uy.edu.ort.battleshipdemo.modelo.Barco;
import uy.edu.ort.battleshipdemo.modelo.Batalla;
import uy.edu.ort.battleshipdemo.modelo.BatallaException;
import uy.edu.ort.battleshipdemo.modelo.Celda;
import uy.edu.ort.battleshipdemo.modelo.Fachada;
import uy.edu.ort.battleshipdemo.observador.Observable;
import uy.edu.ort.battleshipdemo.observador.Observador;

@RestController
@RequestMapping("/batalla")
@SessionScope
public class PresentadorBatalla implements Observador {
    private final Fachada fachada;
    private final ConexionNavegador navegador;
    private Batalla batalla;
    private int rondaMostrada;

    public PresentadorBatalla(Fachada fachada, ConexionNavegador navegador) {
        this.fachada = fachada;
        this.navegador = navegador;
    }

    @PostMapping("/inicio")
    public Commands inicio(@RequestParam int id) throws BatallaException {
        Batalla buscada = fachada.getBatalla(id);
        if (buscada.estaEnPreparacion()) {
            return Commands.create(new Command("irAPreparacion", id));
        }
        dejarDeObservar();
        batalla = buscada;
        batalla.agregarObservador(this);
        Commands comandos = Commands.create(
                new Command("inicializar", new InicializarDto(buscada.getAlto(), buscada.getAncho(),
                        "/batalla/clickEnAguasPropias", "/batalla/clickEnAguasEnemigas")));
        for (Command comando : despliegue(buscada).getCommands()) {
            comandos.add(comando);
        }
        return comandos;
    }

    @PostMapping("/fin")
    public void fin() {
        dejarDeObservar();
    }

    @PostMapping("/clickEnAguasPropias")
    public Commands clickEnAguasPropias() throws BatallaException {
        throw new BatallaException("No puede disparar sobre sus propias aguas");
    }

    @PostMapping("/clickEnAguasEnemigas")
    public Commands clickEnAguasEnemigas(@RequestParam int coordenadaVertical,
            @RequestParam int coordenadaHorizontal) throws BatallaException {
        Batalla actual = batallaActual();
        actual.jugarRonda(rondaMostrada, coordenadaVertical, coordenadaHorizontal);
        return despliegue(actual);
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Batalla.Eventos.cambioBatalla) && batalla != null) {
            navegador.enviarJSON(despliegue(batalla));
        }
    }

    private Commands despliegue(Batalla b) {
        rondaMostrada = b.getRonda();
        Commands r = Commands.create(
                new Command("lugar", b.getLugar()),
                new Command("ronda", b.getRonda()),
                new Command("estado", b.getEstado().getNombre()),
                new Command("bajasEnemigas", bajasEnemigas(b)));
        for (Celda celda : b.getHumano().getOceano().todasLasCeldas()) {
            String valor = valorPropio(celda);
            if (valor != null) {
                r.add(new Command("mostrarAguasPropias",
                        new ValorDto(celda.getFila(), celda.getColumna(), valor)));
            }
        }
        for (Celda celda : b.getMaquina().getOceano().todasLasCeldas()) {
            if (celda.isDisparada()) {
                r.add(new Command("mostrarAguasEnemigas",
                        new ValorDto(celda.getFila(), celda.getColumna(), valorDisparo(celda))));
            }
        }
        for (Celda celda : b.getCeldasEnemigasOcultas()) {
            r.add(new Command("mostrarAguasEnemigas",
                    new ValorDto(celda.getFila(), celda.getColumna(), "barco")));
        }
        return r;
    }

    private String valorPropio(Celda celda) {
        if (celda.isDisparada()) {
            return valorDisparo(celda);
        }
        if (celda.tieneBarco()) {
            return "barco";
        }
        return null;
    }

    private String valorDisparo(Celda celda) {
        if (celda.tieneBarco()) {
            return "impacto";
        }
        return "agua";
    }

    private String bajasEnemigas(Batalla b) {
        String texto = "";
        for (Barco barco : b.getHumano().getBajas()) {
            if (!texto.isEmpty()) {
                texto += " ";
            }
            texto += "{" + barco.getTamanio() + "}";
        }
        if (texto.isEmpty()) {
            return "Ninguna";
        }
        return texto;
    }

    private Batalla batallaActual() throws BatallaException {
        if (batalla == null) {
            throw new BatallaException("No hay una batalla abierta");
        }
        return batalla;
    }

    private void dejarDeObservar() {
        if (batalla != null) {
            batalla.quitarObservador(this);
            batalla = null;
        }
    }
}