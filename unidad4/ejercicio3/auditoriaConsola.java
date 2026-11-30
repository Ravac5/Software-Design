public class auditoriaConsola implements observadorAuditoria {
    @Override
    public void auditar(String mensaje) {
        System.out.println("[AUDITORÍA CONSOLA] " + mensaje);
    }
}
