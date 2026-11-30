import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class registroNotificacion {
    private final String clienteId;
    private final nivelRiesgo nivelAnterior;
    private final nivelRiesgo nivelNuevo;
    private final Instant momento;
    private final List<String> notificadosExitosamente;
    private final List<String> incidencias;

    public registroNotificacion(String clienteId, nivelRiesgo nivelAnterior, nivelRiesgo nivelNuevo,
                                List<String> notificadosExitosamente, List<String> incidencias) {
        this.clienteId = clienteId;
        this.nivelAnterior = nivelAnterior;
        this.nivelNuevo = nivelNuevo;
        this.momento = Instant.now();
        this.notificadosExitosamente = Collections.unmodifiableList(new ArrayList<>(notificadosExitosamente));
        this.incidencias = Collections.unmodifiableList(new ArrayList<>(incidencias));
    }

    public String getClienteId() {
        return clienteId;
    }

    public nivelRiesgo getNivelAnterior() {
        return nivelAnterior;
    }

    public nivelRiesgo getNivelNuevo() {
        return nivelNuevo;
    }

    public Instant getMomento() {
        return momento;
    }

    public List<String> getNotificadosExitosamente() {
        return notificadosExitosamente;
    }

    public List<String> getIncidencias() {
        return incidencias;
    }

    public boolean huboIncidencias() {
        return !incidencias.isEmpty();
    }
}
