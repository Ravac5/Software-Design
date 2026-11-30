public class moduloEstadisticas implements observadorTarea {
    private int cambiosRegistrados = 0;

    @Override
    public void actualizar(eventoTarea evento) {
        cambiosRegistrados++;
        System.out.println("Módulo de Estadísticas: cambio #" + cambiosRegistrados
                + " registrado para '" + evento.getTitulo() + "' (estado: " + evento.getEstadoNuevo() + ")");
    }
}
