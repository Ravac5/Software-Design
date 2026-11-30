import java.util.ArrayList;
import java.util.List;

public abstract class sujetoObservable {
    private final List<observador> observadores = new ArrayList<>();

    public void registrarObservador(observador o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Observador registrado: " + o.getClass().getSimpleName());
        }
    }

    public void eliminarObservador(observador o) {
        if (observadores.remove(o)) {
            System.out.println("Observador eliminado: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(double temperatura) {
        for (observador o : observadores) {
            o.actualizar(temperatura);
        }
    }
}
