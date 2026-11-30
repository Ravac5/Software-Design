import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoCotizacion {
    // CopyOnWriteArrayList permite iterar de forma segura aunque otro hilo
    // suscriba o desuscriba paneles durante la notificacion.
    private final List<observadorCotizacion> observadores = new CopyOnWriteArrayList<>();

    public void suscribir(observadorCotizacion o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Panel suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorCotizacion o) {
        if (observadores.remove(o)) {
            System.out.println("Panel desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(cotizacion cotizacion) {
        for (observadorCotizacion o : observadores) {
            o.actualizar(cotizacion);
        }
    }
}
