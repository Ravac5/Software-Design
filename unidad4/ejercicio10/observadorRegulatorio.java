public interface observadorRegulatorio {
    String getNombre();

    void notificarCambio(perfilRiesgo perfil);
}
