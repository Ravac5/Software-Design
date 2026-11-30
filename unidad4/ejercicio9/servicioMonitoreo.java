public class servicioMonitoreo implements observadorEvento {
    @Override
    public void manejar(evento evento) {
        System.out.println("Monitoreo: intentando procesar " + evento.getTipo() + "...");
        throw new IllegalStateException("fallo simulado del servicio de monitoreo");
    }
}
