import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoPuntuacion {
    // Lista segura ante suscripciones o desuscripciones durante la notificacion.
    private final List<observadorPuntuacion> observadores = new CopyOnWriteArrayList<>();

    public void suscribir(observadorPuntuacion o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Oyente suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorPuntuacion o) {
        if (observadores.remove(o)) {
            System.out.println("Oyente desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarPuntuacion(int puntuacion, int puntosGanados, String motivo) {
        for (observadorPuntuacion o : observadores) {
            o.actualizar(puntuacion, puntosGanados, motivo);
        }
    }
}
