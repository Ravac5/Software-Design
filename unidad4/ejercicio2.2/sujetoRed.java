import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoRed {
    // Lista segura ante suscripciones o desuscripciones durante la notificacion.
    private final List<observadorRed> observadores = new CopyOnWriteArrayList<>();

    public void suscribir(observadorRed o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Componente suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorRed o) {
        if (observadores.remove(o)) {
            System.out.println("Componente desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(estadoRed estado) {
        for (observadorRed o : observadores) {
            o.actualizar(estado);
        }
    }
}
