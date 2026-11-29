public class factoriaComprobanteAR extends factoriaComprobanteFiscal {
    @Override
    public comprobanteFiscal crearComprobante() {
        System.out.println("Enterprise Factory AR: Creating AFIP fiscal receipt...");
        // En un escenario real, aquí se obtendría el CUIT y fecha del contexto
        // Para este ejemplo, usamos valores simulados
        return new comprobanteFiscalAR("20-12345678-9", "2024-01-15");
    }
}