import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoLuz {
    // Lista segura ante suscripciones o desuscripciones durante la notificacion.
    private final List<observadorLuz> observadores = new CopyOnWriteArrayList<>();

    public void suscribir(observadorLuz o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Dispositivo suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorLuz o) {
        if (observadores.remove(o)) {
            System.out.println("Dispositivo desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(int nivelLuminosidad) {
        for (observadorLuz o : observadores) {
            o.actualizar(nivelLuminosidad);
        }
    }
}
