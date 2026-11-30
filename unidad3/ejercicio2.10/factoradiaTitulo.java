public abstract class factoradiaTitulo {
    public abstract tituloPropiedad crearTitulo();

    public boolean validarDatosObligatorios(String jurisdiccion, String identificacion, String fecha) {
        if (jurisdiccion == null || jurisdiccion.isEmpty()) {
            System.out.println("Error: Jurisdicción obligatoria no proporcionada.");
            return false;
        }
        if (identificacion == null || identificacion.isEmpty()) {
            System.out.println("Error: Identificación obligatoria no proporcionada.");
            return false;
        }
        if (fecha == null || fecha.isEmpty()) {
            System.out.println("Error: Fecha obligatoria no proporcionada.");
            return false;
        }
        return true;
    }
}