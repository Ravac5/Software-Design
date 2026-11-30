public class barraControl implements observadorReproductor {
    @Override
    public void actualizar(estadoReproduccion estado, String cancion) {
        String icono;
        if (estado == estadoReproduccion.REPRODUCIENDO) {
            icono = "▶";
        } else if (estado == estadoReproduccion.PAUSADO) {
            icono = "⏸";
        } else {
            icono = "⏹";
        }
        System.out.println("Barra inferior de control: [" + icono + "] " + cancion);
    }
}
