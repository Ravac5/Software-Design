import java.util.ArrayList;
import java.util.List;

public abstract class sujetoStock {
    private final List<observadorStock> observadores = new ArrayList<>();

    public void suscribir(observadorStock o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Departamento suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorStock o) {
        if (observadores.remove(o)) {
            System.out.println("Departamento desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarObservadores(String producto, int stockActual, int stockMinimo) {
        System.out.println("\n[ALERTA] Stock bajo de '" + producto + "' (" + stockActual + " < " + stockMinimo + ")");
        for (observadorStock o : new ArrayList<>(observadores)) {
            o.actualizar(producto, stockActual, stockMinimo);
        }
    }
}
