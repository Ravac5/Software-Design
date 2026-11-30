public class servicioRespaldoEmergencia implements observadorEvento {
    @Override
    public void procesar(eventoSistema evento) {
        System.out.println("Servicio de respaldo: activando contingencia por ["
                + evento.getTipo() + "] en " + evento.getOrigen()
                + ". Resguardando datos antes del fallo. Detalle: " + evento.getMensaje());
    }
}
