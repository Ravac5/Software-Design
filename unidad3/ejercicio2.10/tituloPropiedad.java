public interface tituloPropiedad {
    String getCodigoValidacion();
    String getFirmaDigital();
    String getFormatoDocumento();
    boolean validarIntegridad();
}