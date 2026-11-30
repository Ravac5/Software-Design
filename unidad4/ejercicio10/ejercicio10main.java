public class ejercicio10main {
    public static void main(String[] args) {
        System.out.println("=== Sistema Empresarial de Notificación de Riesgos y Cumplimiento Legal ===\n");

        clienteRiesgo cliente = new clienteRiesgo("CLI-9001", nivelRiesgo.BAJO);

        sistemaCumplimientoLegal cumplimiento = new sistemaCumplimientoLegal();
        sistemaPrevencionLavado prevencion = new sistemaPrevencionLavado();
        sistemaReportesRegulatorios reportes = new sistemaReportesRegulatorios();
        sistemaAuditoriaExterna auditoria = new sistemaAuditoriaExterna();

        cliente.suscribir(cumplimiento);
        cliente.suscribir(prevencion);
        cliente.suscribir(auditoria);   // fallará intencionalmente
        cliente.suscribir(reportes);    // debe ejecutarse aunque auditoría falle

        registroNotificacion primero = cliente.actualizarNivel(nivelRiesgo.MEDIO);
        imprimirRegistro(primero);

        registroNotificacion segundo = cliente.actualizarNivel(nivelRiesgo.ALTO);
        imprimirRegistro(segundo);

        System.out.println("\n--- Se desuscribe el sistema de auditoría externa ---");
        cliente.desuscribir(auditoria);
        registroNotificacion tercero = cliente.actualizarNivel(nivelRiesgo.CRITICO);
        imprimirRegistro(tercero);

        System.out.println("\n--- Intento de actualizar al mismo nivel ---");
        cliente.actualizarNivel(nivelRiesgo.CRITICO);

        System.out.println("\nNivel final del cliente " + cliente.getClienteId() + ": "
                + cliente.getNivelActual());

        System.out.println("\n=== Fin de la demostración ===");
    }

    private static void imprimirRegistro(registroNotificacion registro) {
        if (registro == null) {
            return;
        }
        System.out.println("Registro de notificación (" + registro.getMomento() + "):");
        System.out.println("  Notificados con éxito: " + registro.getNotificadosExitosamente());
        System.out.println("  Incidencias: " + registro.getIncidencias());
        System.out.println("  ¿Hubo incidencias?: " + registro.huboIncidencias());
    }
}
