abstract class factoradiaEnvio {
    public abstract servicioEnvio crearServicioEnvio();

    public boolean validarDestino(String pais, String codigoPostal) {
        if (pais == null || pais.isEmpty()) {
            System.out.println("Error: País de destino obligatorio.");
            return false;
        }
        if (codigoPostal == null || codigoPostal.isEmpty()) {
            System.out.println("Error: Código postal obligatorio.");
            return false;
        }
        return true;
    }
}