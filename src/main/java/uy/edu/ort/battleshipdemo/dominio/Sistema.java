package uy.edu.ort.battleshipdemo.dominio;

import java.util.ArrayList;
import java.util.List;

public class Sistema {
    private final List<TipoBarco> tiposBarco = new ArrayList<>();
    private final List<TacticaDeJuego> tacticas = new ArrayList<>();
    private final List<Batalla> batallas = new ArrayList<>();

    public void agregarTipoBarco(TipoBarco tipoBarco) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarTipoBarco'");
    }

    public void agregarTactica(Espiral secuencial) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarTactica'");
    }

    public void agregarTactica(Secuencial secuencial) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarTactica'");
    }

    public void agregarTactica(CazaYAtaque cazaYAtaque) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarTactica'");
    }

    public void agregarBatalla(Batalla nueva) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarBatalla'");
    }

    public TacticaDeJuego getTactica(String tactica) {
        throw new UnsupportedOperationException("Unimplemented method 'getTactica'");
    }

    public TipoBarco getTipoBarco(String string) {
        throw new UnsupportedOperationException("Unimplemented method 'getTipoBarco'");
    }

    public List<TipoBarco> getTiposBarco() {
        throw new UnsupportedOperationException("Unimplemented method 'getTiposBarco'");
    }

    public List<TacticaDeJuego> getTacticas() {
        throw new UnsupportedOperationException("Unimplemented method 'getTacticas'");
    }

    public List<Batalla> getBatallas() {
        throw new UnsupportedOperationException("Unimplemented method 'getBatallas'");
    }
}