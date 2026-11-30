public class servicioAuditoria implements observadorEvento {
    @Override
    public void manejar(evento evento) {
        System.out.println("Auditoría: registrando " + evento.getTipo() + " -> " + evento.getPayload());
    }
}
