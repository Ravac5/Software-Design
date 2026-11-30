import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class cuentaCorporativa {
    private final String id;
    private final String titular;
    private nivelRiesgo nivelActual;
    // Lista completamente segura ante entornos multihilo.
    private final CopyOnWriteArrayList<observadorRegulatorio> observadores = new CopyOnWriteArrayList<>();

    public cuentaCorporativa(String id, String titular, nivelRiesgo nivelInicial) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El identificador de cuenta no puede estar vacío.");
        }
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede estar vacío.");
        }
        if (nivelInicial == null) {
            throw new IllegalArgumentException("El nivel de riesgo inicial no puede ser nulo.");
        }
        this.id = id.trim().toUpperCase();
        this.titular = titular;
        this.nivelActual = nivelInicial;
    }

    public String getId() {
        return id;
    }

    public String getTitular() {
        return titular;
    }

    public synchronized nivelRiesgo getNivelActual() {
        return nivelActual;
    }

    public void registrarObservador(observadorRegulatorio observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador regulatorio registrado: " + observador.getNombreEntidad());
        }
    }

    public void removerObservador(observadorRegulatorio observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador regulatorio removido: " + observador.getNombreEntidad());
        }
    }

    public synchronized registroAuditoria actualizarNivelRiesgo(nivelRiesgo nuevoNivel) {
        if (nuevoNivel == null) {
            throw new IllegalArgumentException("El nuevo nivel de riesgo no puede ser nulo.");
        }
        if (nuevoNivel == nivelActual) {
            System.out.println("Sin cambios para cuenta " + id + ": el nivel ya es " + nivelActual + ".");
            return null;
        }

        nivelRiesgo nivelAnterior = nivelActual;
        nivelActual = nuevoNivel;

        System.out.println("\nCuenta " + id + " (" + titular + "): riesgo "
                + nivelAnterior + " -> " + nivelActual);
        System.out.println("Iniciando notificación secuencial y controlada a observadores regulatorios...");

        eventoRiesgo evento = new eventoRiesgo(id, titular, nivelAnterior, nivelActual);
        List<resultadoNotificacion> resultados = new ArrayList<>();

        for (observadorRegulatorio observador : observadores) {
            try {
                observador.procesar(evento);
                resultados.add(new resultadoNotificacion(
                        observador.getNombreEntidad(),
                        true,
                        "Notificación procesada correctamente."));
            } catch (Exception e) {
                // Aislamiento de errores: la falla de un observador no bloquea a los demás.
                resultados.add(new resultadoNotificacion(
                        observador.getNombreEntidad(),
                        false,
                        "Incidencia: " + e.getMessage()));
                System.out.println("Aislamiento de error: falla en " + observador.getNombreEntidad()
                        + " -> " + e.getMessage());
            }
        }

        registroAuditoria registro = new registroAuditoria(id, nivelAnterior, nivelActual, resultados);
        System.out.println("Registro de auditoría generado para cuenta " + id + ".");
        return registro;
    }
}
