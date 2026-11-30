import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class busEventos {
    // Indice por tipo de evento para enrutar sin recorrer todos los suscriptores.
    private final Map<String, List<observadorEvento>> suscriptores = new ConcurrentHashMap<>();

    public void suscribir(String tipo, observadorEvento o) {
        if (tipo == null || o == null) {
            return;
        }
        List<observadorEvento> lista = suscriptores.computeIfAbsent(
                tipo, clave -> new CopyOnWriteArrayList<>());
        if (!lista.contains(o)) {
            lista.add(o);
            System.out.println("[Bus] " + o.getClass().getSimpleName() + " suscrito a " + tipo);
        }
    }

    public void desuscribir(String tipo, observadorEvento o) {
        if (tipo == null || o == null) {
            return;
        }
        List<observadorEvento> lista = suscriptores.get(tipo);
        if (lista != null && lista.remove(o)) {
            System.out.println("[Bus] " + o.getClass().getSimpleName() + " desuscrito de " + tipo);
        }
    }

    public void publicar(evento evento) {
        System.out.println("\n[Bus] Evento publicado: " + evento.getTipo() + " -> " + evento.getPayload());

        List<observadorEvento> lista = suscriptores.get(evento.getTipo());
        if (lista == null || lista.isEmpty()) {
            System.out.println("[Bus] No hay suscriptores registrados para " + evento.getTipo());
            return;
        }

        for (observadorEvento o : lista) {
            try {
                o.manejar(evento);
            } catch (Exception e) {
                // Un fallo aislado no debe interrumpir la notificacion a los demas.
                System.out.println("[Bus] Error en " + o.getClass().getSimpleName()
                        + ": " + e.getMessage() + " (se continua con los demas observadores)");
            }
        }
    }
}
