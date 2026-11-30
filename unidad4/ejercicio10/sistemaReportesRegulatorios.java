public class sistemaReportesRegulatorios implements observadorRegulatorio {
    @Override
    public String getNombre() {
        return "Reportes Regulatorios";
    }

    @Override
    public void notificarCambio(perfilRiesgo perfil) {
        System.out.println("Reportes Regulatorios: generando reporte obligatorio de "
                + perfil.getClienteId() + " (" + perfil.getNivelAnterior()
                + " -> " + perfil.getNivelNuevo() + ")");
    }
}
