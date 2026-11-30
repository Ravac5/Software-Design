import java.util.ArrayList;
import java.util.List;

public abstract class sujetoBoton {
    private final List<observadorClic> observadores = new ArrayList<>();

    public void registrarObservador(observadorClic o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Observador registrado: " + o.getClass().getSimpleName());
        }
    }

    public void eliminarObservador(observadorClic o) {
        if (observadores.remove(o)) {
            System.out.println("Observador eliminado: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarClic(String nombreBoton) {
        for (observadorClic o : new ArrayList<>(observadores)) {
            o.alHacerClic(nombreBoton);
        }
    }
}
