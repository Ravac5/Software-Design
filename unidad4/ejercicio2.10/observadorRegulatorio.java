public interface observadorRegulatorio {
    String getNombreEntidad();

    void procesar(eventoRiesgo evento) throws Exception;
}
