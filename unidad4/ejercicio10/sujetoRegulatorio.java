import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class sujetoRegulatorio {
    // CopyOnWriteArrayList permite suscribir/desuscribir mientras otro hilo notifica.
    private final List<observadorRegulatorio> observadores = new CopyOnWriteArrayList<>();

    public void suscribir(observadorRegulatorio o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Observador regulatorio suscrito: " + o.getNombre());
        }
    }

    public void desuscribir(observadorRegulatorio o) {
        if (o != null && observadores.remove(o)) {
            System.out.println("Observador regulatorio desuscrito: " + o.getNombre());
        }
    }

    protected registroNotificacion notificarObservadores(perfilRiesgo perfil) {
        List<String> exitosos = new ArrayList<>();
        List<String> incidencias = new ArrayList<>();

        // Ejecucion secuencial y controlada: cada fallo queda aislado.
        for (observadorRegulatorio o : observadores) {
            try {
                o.notificarCambio(perfil);
                exitosos.add(o.getNombre());
            } catch (Exception e) {
                incidencias.add(o.getNombre() + ": " + e.getMessage());
            }
        }

        return new registroNotificacion(
                perfil.getClienteId(),
                perfil.getNivelAnterior(),
                perfil.getNivelNuevo(),
                exitosos,
                incidencias);
    }
}
