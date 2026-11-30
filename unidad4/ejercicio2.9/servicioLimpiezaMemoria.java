public class servicioLimpiezaMemoria implements observadorEvento {
    @Override
    public void procesar(eventoSistema evento) {
        System.out.println("Servicio de limpieza de memoria: liberando caché y procesos no críticos en "
                + evento.getOrigen() + ". Detalle: " + evento.getMensaje());
    }
}
