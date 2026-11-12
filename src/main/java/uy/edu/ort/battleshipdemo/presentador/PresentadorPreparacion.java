package uy.edu.ort.battleshipdemo.presentador;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;
import uy.edu.ort.battleshipdemo.modelo.Batalla;
import uy.edu.ort.battleshipdemo.modelo.BatallaException;
import uy.edu.ort.battleshipdemo.modelo.Celda;
import uy.edu.ort.battleshipdemo.modelo.Fachada;
import uy.edu.ort.battleshipdemo.modelo.Oceano;
import uy.edu.ort.battleshipdemo.modelo.Orientacion;
import uy.edu.ort.battleshipdemo.modelo.TacticaDeJuego;
import uy.edu.ort.battleshipdemo.modelo.TipoBarco;
import uy.edu.ort.battleshipdemo.observador.Observable;
import uy.edu.ort.battleshipdemo.observador.Observador;

@RestController
@RequestMapping("/preparacion")
@SessionScope
public class PresentadorPreparacion implements Observador {
    private final Fachada fachada;
    private final ConexionNavegador navegador;
    private Batalla batalla;
    private Orientacion orientacion = Orientacion.todas().get(0);

    public PresentadorPreparacion(Fachada fachada, ConexionNavegador navegador) {
        this.fachada = fachada;
        this.navegador = navegador;
    }

    @PostMapping("/inicio")
    public Commands inicio(@RequestParam(required = false) Integer id) throws BatallaException {
        if (id == null) {
            return paso1();
        }
        Batalla existente = fachada.getBatalla(id);
        if (!existente.estaEnPreparacion()) {
            return Commands.create(new Command("irABatalla", id));
        }
        return paso2(existente);
    }

    @PostMapping("/fin")
    public void fin() {
        dejarDeObservar();
    }

    @PostMapping("/crear")
    public Commands crear(@RequestParam(defaultValue = "") String lugar,
            @RequestParam int posTactica,
            @RequestParam int horizontales,
            @RequestParam int verticales,
            @RequestParam List<Integer> cantidades) throws BatallaException {
        Batalla nueva = fachada.crearBatalla(lugar, posTactica, horizontales, verticales, cantidades);
        return paso2(nueva);
    }

    @PostMapping("/clickEnAguasPropias")
    public Commands clickEnAguasPropias(@RequestParam int coordenadaVertical,
            @RequestParam int coordenadaHorizontal) throws BatallaException {
        Batalla actual = batallaActual();
        actual.ubicarBarco(orientacion, coordenadaVertical, coordenadaHorizontal);
        return comandosDespliegue(actual);
    }

    @PostMapping("/clickEnAguasEnemigas")
    public Commands clickEnAguasEnemigas() throws BatallaException {
        throw new BatallaException("No puede ubicar barcos en aguas enemigas");
    }

    @PostMapping("/cambiarOrientacion")
    public Commands cambiarOrientacion(@RequestParam int posOrientacion) throws BatallaException {
        List<Orientacion> todas = Orientacion.todas();
        if (posOrientacion < 0 || posOrientacion >= todas.size()) {
            throw new BatallaException("Orientación inválida");
        }
        orientacion = todas.get(posOrientacion);
        return Commands.create(new Command("leyenda", leyenda(batallaActual())));
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() throws BatallaException {
        Batalla actual = batallaActual();
        actual.iniciarCombate();
        return Commands.create(new Command("irABatalla", actual.getId()));
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (!evento.equals(Batalla.Eventos.cambioBatalla) || batalla == null) {
            return;
        }
        if (!batalla.estaEnPreparacion()) {
            navegador.enviarJSON(Commands.create(new Command("irABatalla", batalla.getId())));
            return;
        }
        navegador.enviarJSON(comandosDespliegue(batalla));
    }

    private Commands paso1() {
        dejarDeObservar();
        return Commands.create(
                new Command("limites", limites()),
                new Command("tacticas", nombresTacticas()),
                new Command("tiposBarco", tiposBarco()),
                new Command("mostrarPaso1", null));
    }

    private Commands paso2(Batalla nueva) {
        dejarDeObservar();
        batalla = nueva;
        batalla.agregarObservador(this);
        orientacion = Orientacion.todas().get(0);
        Commands comandos = Commands.create(
                new Command("mostrarPaso2", nueva.getLugar()),
                new Command("orientaciones", nombresOrientaciones()),
                new Command("inicializar", new InicializarDto(nueva.getAlto(), nueva.getAncho(),
                        "/preparacion/clickEnAguasPropias", "/preparacion/clickEnAguasEnemigas")));
        for (Command comando : comandosDespliegue(nueva).getCommands()) {
            comandos.add(comando);
        }
        return comandos;
    }

    private Commands comandosDespliegue(Batalla b) {
        Commands r = Commands.create(
                new Command("barcosDisponibles", nombresBarcosPorUbicar(b)),
                new Command("leyenda", leyenda(b)));
        for (Celda celda : b.getCeldasPropiasOcupadas()) {
            r.add(new Command("mostrarAguasPropias",
                    new ValorDto(celda.getFila(), celda.getColumna(), "barco")));
        }
        return r;
    }

    private String leyenda(Batalla b) {
        List<TipoBarco> pendientes = b.barcosPorUbicar();
        if (pendientes.isEmpty()) {
            return "Batalla preparada";
        }
        return "Posicione su " + pendientes.get(0).getNombre().toLowerCase()
                + " en forma " + orientacion.getNombre().toLowerCase();
    }

    private Batalla batallaActual() throws BatallaException {
        if (batalla == null) {
            throw new BatallaException("No hay una batalla en preparación");
        }
        return batalla;
    }

    private void dejarDeObservar() {
        if (batalla != null) {
            batalla.quitarObservador(this);
            batalla = null;
        }
    }

    private LimitesDto limites() {
        return new LimitesDto(Oceano.MIN_CELDAS, Oceano.MAX_CELDAS, Batalla.CANTIDAD_MAXIMA_POR_TIPO);
    }

    private List<String> nombresTacticas() {
        List<String> r = new ArrayList<>();
        for (TacticaDeJuego tactica : fachada.getTacticas()) {
            r.add(tactica.getNombre());
        }
        return r;
    }

    private List<TipoBarcoDto> tiposBarco() {
        return TipoBarcoDto.listaDtos(fachada.getTiposBarco());
    }

    private List<String> nombresOrientaciones() {
        List<String> r = new ArrayList<>();
        for (Orientacion o : Orientacion.todas()) {
            r.add(o.getNombre());
        }
        return r;
    }

    private List<String> nombresBarcosPorUbicar(Batalla b) {
        List<String> r = new ArrayList<>();
        for (TipoBarco tipo : b.barcosPorUbicar()) {
            r.add(tipo.getNombre());
        }
        return r;
    }
}