import java.util.ArrayList;
import java.util.List;

public abstract class sujetoAuditoria {
    private final List<observadorAuditoria> observadores = new ArrayList<>();

    public void suscribir(observadorAuditoria o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Auditor suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorAuditoria o) {
        if (observadores.remove(o)) {
            System.out.println("Auditor desuscrito: " + o.getClass().getSimpleName());
        }
    }

    protected void notificarEvento(String mensaje) {
        for (observadorAuditoria o : new ArrayList<>(observadores)) {
            o.auditar(mensaje);
        }
    }
}
