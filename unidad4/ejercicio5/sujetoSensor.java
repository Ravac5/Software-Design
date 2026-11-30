import java.util.ArrayList;
import java.util.List;

public abstract class sujetoSensor {
    private final List<observadorHumo> observadores = new ArrayList<>();

    public void suscribir(observadorHumo o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("  -> " + o.getClass().getSimpleName() + " suscrito a la fuente de peligro");
        }
    }

    public void desuscribir(observadorHumo o) {
        if (observadores.remove(o)) {
            System.out.println("  -> " + o.getClass().getSimpleName() + " desuscrito de la fuente de peligro");
        }
    }

    protected void notificarEmergencia(String idSensor, String ubicacion, int nivelHumo) {
        for (observadorHumo o : new ArrayList<>(observadores)) {
            o.alertar(idSensor, ubicacion, nivelHumo);
        }
    }
}
