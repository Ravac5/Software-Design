public class ejercicio2_10main {
    public static void main(String[] args) {
        System.out.println("=== Sistema Empresarial de Cumplimiento Normativo y Auditoría de Riesgos ===\n");

        cuentaCorporativa cuenta = new cuentaCorporativa("CC-9001", "Inversiones Andinas S.A.", nivelRiesgo.BAJO);

        subsistemaPrevencionLavado pld = new subsistemaPrevencionLavado();
        subsistemaAnalisisLegal legal = new subsistemaAnalisisLegal();
        subsistemaNotificacionRegulatoria regulatorio = new subsistemaNotificacionRegulatoria(true);

        System.out.println("--- Registro de observadores regulatorios obligatorios ---");
        cuenta.registrarObservador(pld);
        cuenta.registrarObservador(legal);
        cuenta.registrarObservador(regulatorio);

        System.out.println("\n--- Modificación de riesgo: BAJO -> MEDIO ---");
        registroAuditoria auditoria1 = cuenta.actualizarNivelRiesgo(nivelRiesgo.MEDIO);
        imprimirAuditoria(auditoria1);

        System.out.println("\n--- Falla simulada en subsistema regulatorio ---");
        regulatorio.setDisponible(false);

        System.out.println("\n--- Modificación de riesgo: MEDIO -> CRITICO ---");
        registroAuditoria auditoria2 = cuenta.actualizarNivelRiesgo(nivelRiesgo.CRITICO);
        imprimirAuditoria(auditoria2);

        System.out.println("\n--- Verificación de inmutabilidad del registro ---");
        try {
            auditoria2.getResultados().add(
                    new resultadoNotificacion("Entidad falsa", true, "No debería permitirse"));
        } catch (UnsupportedOperationException e) {
            System.out.println("Registro inmutable: no se permite modificar los resultados de auditoría.");
        }

        System.out.println("\n--- Intento de cambio al mismo nivel ---");
        cuenta.actualizarNivelRiesgo(nivelRiesgo.CRITICO);

        System.out.println("\n=== Fin de la demostración ===");
    }

    private static void imprimirAuditoria(registroAuditoria auditoria) {
        if (auditoria == null) {
            System.out.println("No se generó registro de auditoría.");
            return;
        }
        System.out.println("Auditoría [" + auditoria.getMarcaTiempo() + "] cuenta "
                + auditoria.getCuentaId() + ": " + auditoria.getNivelAnterior()
                + " -> " + auditoria.getNivelNuevo());
        for (resultadoNotificacion resultado : auditoria.getResultados()) {
            String estado = resultado.isExitoso() ? "EXITOSO" : "INCIDENCIA";
            System.out.println(" - " + resultado.getEntidad() + ": " + estado
                    + " | " + resultado.getDetalle());
        }
    }
}
