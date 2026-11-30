public class monitorRed extends sujetoRed {
    private estadoRed estadoActual = estadoRed.DESCONECTADO;

    public estadoRed getEstadoActual() {
        return estadoActual;
    }

    public void cambiarEstado(estadoRed nuevoEstado) {
        if (nuevoEstado == null) {
            System.out.println("Estado de red rechazado: valor nulo.");
            return;
        }
        if (nuevoEstado == estadoActual) {
            System.out.println("El estado de red ya es " + estadoActual + ".");
            return;
        }

        estadoActual = nuevoEstado;
        System.out.println("\nMonitor de red: estado -> " + estadoActual);
        notificarObservadores(estadoActual);
    }
}
