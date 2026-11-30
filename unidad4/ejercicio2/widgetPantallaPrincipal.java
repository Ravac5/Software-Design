public class widgetPantallaPrincipal implements observadorReproductor {
    @Override
    public void actualizar(estadoReproduccion estado, String cancion) {
        System.out.println("Widget de pantalla principal: " + estado + " | " + cancion);
    }
}
