public class sistemaPrevencionLavado implements observadorRegulatorio {
    @Override
    public String getNombre() {
        return "Prevención de Lavado";
    }

    @Override
    public void notificarCambio(perfilRiesgo perfil) {
        if (perfil.getNivelNuevo() == nivelRiesgo.ALTO || perfil.getNivelNuevo() == nivelRiesgo.CRITICO) {
            System.out.println("Prevención de Lavado: activando seguimiento reforzado para "
                    + perfil.getClienteId());
        } else {
            System.out.println("Prevención de Lavado: sin acción adicional para "
                    + perfil.getClienteId());
        }
    }
}
