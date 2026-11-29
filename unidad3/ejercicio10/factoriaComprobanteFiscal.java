public abstract class factoriaComprobanteFiscal {
    public abstract comprobanteFiscal crearComprobante();

    public boolean validarDatosObligatorios(String pais, String rfc, String fecha) {
        if (pais == null || pais.isEmpty()) {
            System.out.println("Error: País obligatorio no proporcionado.");
            return false;
        }
        if (rfc == null || rfc.isEmpty()) {
            System.out.println("Error: RFC obligatorio no proporcionado.");
            return false;
        }
        if (fecha == null || fecha.isEmpty()) {
            System.out.println("Error: Fecha obligatoria no proporcionada.");
            return false;
        }
        return true;
    }
}