import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class registroAuditoria {
    private final String cuentaId;
    private final nivelRiesgo nivelAnterior;
    private final nivelRiesgo nivelNuevo;
    private final LocalDateTime marcaTiempo;
    private final List<resultadoNotificacion> resultados;

    public registroAuditoria(String cuentaId, nivelRiesgo nivelAnterior, nivelRiesgo nivelNuevo,
            List<resultadoNotificacion> resultados) {
        this.cuentaId = cuentaId;
        this.nivelAnterior = nivelAnterior;
        this.nivelNuevo = nivelNuevo;
        this.marcaTiempo = LocalDateTime.now();
        this.resultados = Collections.unmodifiableList(new ArrayList<>(resultados));
    }

    public String getCuentaId() {
        return cuentaId;
    }

    public nivelRiesgo getNivelAnterior() {
        return nivelAnterior;
    }

    public nivelRiesgo getNivelNuevo() {
        return nivelNuevo;
    }

    public LocalDateTime getMarcaTiempo() {
        return marcaTiempo;
    }

    public List<resultadoNotificacion> getResultados() {
        return resultados;
    }
}
