import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoPrecio {
    // Lista segura ante suscripciones o desuscripciones durante la notificacion.
    private final List<observadorPrecio> observadores = new CopyOnWriteArrayList<>();

    public void suscribir(observadorPrecio o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Canal suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorPrecio o) {
        if (observadores.remove(o)) {
            System.out.println("Canal desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(String nombreProducto, double precioAnterior, double precioNuevo,
            double porcentajeRebaja) {
        for (observadorPrecio o : observadores) {
            o.actualizar(nombreProducto, precioAnterior, precioNuevo, porcentajeRebaja);
        }
    }
}
