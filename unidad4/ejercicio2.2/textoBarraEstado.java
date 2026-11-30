public class textoBarraEstado implements observadorRed {
    @Override
    public void actualizar(estadoRed estado) {
        String mensaje;
        switch (estado) {
            case CONECTADO:
                mensaje = "Conexión establecida";
                break;
            case INTERMITENTE:
                mensaje = "Señal inestable, reintentando...";
                break;
            default:
                mensaje = "Sin conexión a la red";
                break;
        }
        System.out.println("Barra de estado: " + mensaje);
    }
}
