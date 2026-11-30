import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class busEventos {
    // Estructura indexada por tipo de alerta para optimizar el enrutamiento.
    private final ConcurrentMap<tipoAlerta, CopyOnWriteArrayList<observadorEvento>> suscriptores =
            new ConcurrentHashMap<>();
    private final ExecutorService despachador = Executors.newSingleThreadExecutor();

    public void suscribir(tipoAlerta tipo, observadorEvento observador) {
        if (tipo == null || observador == null) {
            System.out.println("Suscripción rechazada: tipo u observador nulo.");
            return;
        }
        suscriptores.computeIfAbsent(tipo, t -> new CopyOnWriteArrayList<>());
        List<observadorEvento> lista = suscriptores.get(tipo);
        if (!lista.contains(observador)) {
            lista.add(observador);
            System.out.println("Suscriptor registrado en [" + tipo + "]: "
                    + observador.getClass().getSimpleName());
        }
    }

    public void desuscribir(tipoAlerta tipo, observadorEvento observador) {
        if (tipo == null || observador == null) {
            return;
        }
        List<observadorEvento> lista = suscriptores.get(tipo);
        if (lista != null && lista.remove(observador)) {
            System.out.println("Suscriptor removido de [" + tipo + "]: "
                    + observador.getClass().getSimpleName());
        }
    }

    public void publicar(eventoSistema evento) {
        if (evento == null || evento.getTipo() == null) {
            System.out.println("Publicación rechazada: evento inválido.");
            return;
        }

        System.out.println("\nBus: evento recibido [" + evento.getTipo()
                + " | " + evento.getNivelSeveridad()
                + "] desde " + evento.getOrigen()
                + " -> " + evento.getMensaje());

        despachador.submit(() -> despachar(evento));
    }

    private void despachar(eventoSistema evento) {
        List<observadorEvento> lista = suscriptores.get(evento.getTipo());
        if (lista == null || lista.isEmpty()) {
            System.out.println("Bus: sin suscriptores para [" + evento.getTipo() + "].");
            return;
        }

        for (observadorEvento observador : lista) {
            try {
                observador.procesar(evento);
            } catch (Exception e) {
                // Robustez: un fallo en un observador no interrumpe a los demás.
                System.out.println("Bus: error en observador " + observador.getClass().getSimpleName()
                        + " al procesar [" + evento.getTipo() + "]: " + e.getMessage());
            }
        }
    }

    public void esperar() {
        try {
            despachador.submit(() -> { }).get(5, TimeUnit.SECONDS);
        } catch (Exception e) {
            System.out.println("Bus: error al esperar el despacho: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    public void cerrar() {
        despachador.shutdown();
        try {
            if (!despachador.awaitTermination(5, TimeUnit.SECONDS)) {
                despachador.shutdownNow();
            }
        } catch (InterruptedException e) {
            despachador.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
