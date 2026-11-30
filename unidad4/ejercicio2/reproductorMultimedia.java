public class reproductorMultimedia extends sujetoReproductor {
    private estadoReproduccion estado = estadoReproduccion.DETENIDO;
    private String cancionActual = "Sin canción";

    public estadoReproduccion getEstado() {
        return estado;
    }

    public String getCancionActual() {
        return cancionActual;
    }

    public void reproducir(String cancion) {
        this.cancionActual = cancion;
        this.estado = estadoReproduccion.REPRODUCIENDO;
        System.out.println("\nReproductor: reproduciendo \"" + cancion + "\"");
        notificarObservadores(estado, cancionActual);
    }

    public void pausar() {
        this.estado = estadoReproduccion.PAUSADO;
        System.out.println("\nReproductor: pausado \"" + cancionActual + "\"");
        notificarObservadores(estado, cancionActual);
    }

    public void detener() {
        this.estado = estadoReproduccion.DETENIDO;
        System.out.println("\nReproductor: detenido");
        notificarObservadores(estado, cancionActual);
    }

    public void cambiarCancion(String cancion) {
        this.cancionActual = cancion;
        this.estado = estadoReproduccion.REPRODUCIENDO;
        System.out.println("\nReproductor: cambiando a \"" + cancion + "\"");
        notificarObservadores(estado, cancionActual);
    }
}
