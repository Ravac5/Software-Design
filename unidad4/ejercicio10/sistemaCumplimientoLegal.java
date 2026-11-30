public class sistemaCumplimientoLegal implements observadorRegulatorio {
    @Override
    public String getNombre() {
        return "Cumplimiento Legal";
    }

    @Override
    public void notificarCambio(perfilRiesgo perfil) {
        System.out.println("Cumplimiento Legal: evaluando cliente " + perfil.getClienteId()
                + " con nuevo nivel " + perfil.getNivelNuevo());
    }
}
