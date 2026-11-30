public class servicioEscaladoAutomatico implements observadorEvento {
    @Override
    public void procesar(eventoSistema evento) {
        System.out.println("Servicio de escalado: iniciando escalado automático por ["
                + evento.getTipo() + "] en " + evento.getOrigen()
                + " (" + evento.getNivelSeveridad() + ") - " + evento.getMensaje());
    }
}
