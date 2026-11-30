public class servicioAuditoriaInestable implements observadorEvento {
    @Override
    public void procesar(eventoSistema evento) {
        throw new RuntimeException("Fallo simulado al escribir en el registro de auditoría");
    }
}
