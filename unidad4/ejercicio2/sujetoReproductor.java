import java.util.ArrayList;
import java.util.List;

public abstract class sujetoReproductor {
    private final List<observadorReproductor> observadores = new ArrayList<>();

    public synchronized void registrarObservador(observadorReproductor o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Vista suscrita: " + o.getClass().getSimpleName());
        }
    }

    public synchronized void eliminarObservador(observadorReproductor o) {
        if (observadores.remove(o)) {
            System.out.println("Vista desuscrita: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(estadoReproduccion estado, String cancion) {
        List<observadorReproductor> copia;
        synchronized (this) {
            copia = new ArrayList<>(observadores);
        }
        for (observadorReproductor o : copia) {
            o.actualizar(estado, cancion);
        }
    }
}
