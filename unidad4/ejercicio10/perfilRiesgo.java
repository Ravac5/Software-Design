public final class perfilRiesgo {
    private final String clienteId;
    private final nivelRiesgo nivelAnterior;
    private final nivelRiesgo nivelNuevo;

    public perfilRiesgo(String clienteId, nivelRiesgo nivelAnterior, nivelRiesgo nivelNuevo) {
        this.clienteId = clienteId;
        this.nivelAnterior = nivelAnterior;
        this.nivelNuevo = nivelNuevo;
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
}
