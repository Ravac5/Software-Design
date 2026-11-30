public class tituloPropiedadEstatal implements tituloPropiedad {
    private final String codigoValidacion;
    private final String firmaDigital;
    private final String formatoDocumento;

    public tituloPropiedadEstatal(String codigo, String firma) {
        this.codigoValidacion = codigo;
        this.firmaDigital = firma;
        this.formatoDocumento = "Título de Propiedad Estatal - Formato Carta";
    }

    @Override
    public String getCodigoValidacion() {
        return this.codigoValidacion;
    }

    @Override
    public String getFirmaDigital() {
        return this.firmaDigital;
    }

    @Override
    public String getFormatoDocumento() {
        return this.formatoDocumento;
    }

    @Override
    public boolean validarIntegridad() {
        return this.codigoValidacion != null && !this.codigoValidacion.isEmpty()
                && this.firmaDigital != null && !this.firmaDigital.isEmpty();
    }
}