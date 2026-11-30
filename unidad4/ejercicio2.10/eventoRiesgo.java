public final class eventoRiesgo {
    private final String cuentaId;
    private final String titular;
    private final nivelRiesgo nivelAnterior;
    private final nivelRiesgo nivelNuevo;

    public eventoRiesgo(String cuentaId, String titular, nivelRiesgo nivelAnterior, nivelRiesgo nivelNuevo) {
        this.cuentaId = cuentaId;
        this.titular = titular;
        this.nivelAnterior = nivelAnterior;
        this.nivelNuevo = nivelNuevo;
    }

    public String getCuentaId() {
        return cuentaId;
    }

    public String getTitular() {
        return titular;
    }

    public nivelRiesgo getNivelAnterior() {
        return nivelAnterior;
    }

    public nivelRiesgo getNivelNuevo() {
        return nivelNuevo;
    }
}
