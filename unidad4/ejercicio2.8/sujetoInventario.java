import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoInventario {
    // Lista segura ante modificaciones durante la notificación.
    private final List<observadorInventario> observadores = new CopyOnWriteArrayList<>();

    public void suscribir(observadorInventario o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Observador suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorInventario o) {
        if (observadores.remove(o)) {
            System.out.println("Observador desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(eventoInventario evento) {
        for (observadorInventario o : observadores) {
            o.actualizar(evento);
        }
    }
}
