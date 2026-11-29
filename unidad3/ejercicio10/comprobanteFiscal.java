public interface comprobanteFiscal {
    String getNumeroAutorizacion();
    String getSelloDigital();
    String getFormatoXML();
    boolean validarIntegridad();
}