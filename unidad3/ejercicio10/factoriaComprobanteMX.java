public class factoriaComprobanteMX extends factoriaComprobanteFiscal {
    @Override
    public comprobanteFiscal crearComprobante() {
        System.out.println("Enterprise Factory MX: Creating MX CFDI fiscal receipt...");
        // En un escenario real, aquí se obtendría el RFC y fecha del contexto
        // Para este ejemplo, usamos valores simulados
        return new comprobanteFiscalMX("XAXX010101000", "2024-01-15");
    }
}