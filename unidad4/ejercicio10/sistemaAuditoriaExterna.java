public class sistemaAuditoriaExterna implements observadorRegulatorio {
    @Override
    public String getNombre() {
        return "Auditoría Externa";
    }

    @Override
    public void notificarCambio(perfilRiesgo perfil) {
        System.out.println("Auditoría Externa: intentando enviar traza de " + perfil.getClienteId() + "...");
        throw new IllegalStateException("timeout del servicio externo");
    }
}
