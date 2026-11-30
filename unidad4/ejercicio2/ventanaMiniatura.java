public class ventanaMiniatura implements observadorReproductor {
    @Override
    public void actualizar(estadoReproduccion estado, String cancion) {
        System.out.println("Ventana flotante de miniatura: \"" + cancion + "\" - " + estado);
    }
}
