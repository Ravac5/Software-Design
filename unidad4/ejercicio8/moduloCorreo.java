public class moduloCorreo implements observadorTarea {
    @Override
    public void actualizar(eventoTarea evento) {
        System.out.println("Módulo de Correo: aviso enviado por '" + evento.getTitulo()
                + "' (" + evento.getEstadoAnterior() + " -> " + evento.getEstadoNuevo() + ")");
    }
}
