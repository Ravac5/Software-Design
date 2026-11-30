public class clienteRiesgo extends sujetoRegulatorio {
    private final String clienteId;
    private nivelRiesgo nivelActual;

    public clienteRiesgo(String clienteId, nivelRiesgo nivelInicial) {
        if (clienteId == null || clienteId.isEmpty()) {
            throw new IllegalArgumentException("El identificador del cliente es obligatorio.");
        }
        this.clienteId = clienteId;
        this.nivelActual = nivelInicial == null ? nivelRiesgo.BAJO : nivelInicial;
    }

    public String getClienteId() {
        return clienteId;
    }

    public synchronized nivelRiesgo getNivelActual() {
        return nivelActual;
    }

    public synchronized registroNotificacion actualizarNivel(nivelRiesgo nuevoNivel) {
        if (nuevoNivel == null) {
            System.out.println("Actualización rechazada: nivel de riesgo nulo.");
            return null;
        }
        if (nuevoNivel == nivelActual) {
            System.out.println("El cliente " + clienteId + " ya tiene el nivel " + nivelActual + ".");
            return null;
        }

        nivelRiesgo anterior = nivelActual;
        nivelActual = nuevoNivel;

        perfilRiesgo perfil = new perfilRiesgo(clienteId, anterior, nuevoNivel);
        System.out.println("\nCliente " + clienteId + ": riesgo " + anterior + " -> " + nuevoNivel);

        return notificarObservadores(perfil);
    }
}
