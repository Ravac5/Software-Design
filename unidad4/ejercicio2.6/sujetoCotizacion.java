import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoCotizacion {
    // Lista segura ante modificaciones simultáneas durante la notificación.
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

    protected void notificarObservadores(cotizacion cotizacionActualizada) {
        for (observadorCotizacion o : observadores) {
            o.actualizar(cotizacionActualizada);
        }
    }
}
