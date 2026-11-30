public class factoriaTituloEstatal extends factoradiaTitulo {
    @Override
    public tituloPropiedad crearTitulo() {
        System.out.println("Enterprise Factory State: Creating state title deed...");
        // En un escenario real, se obtendrían los datos del contexto
        return new tituloPropiedadEstatal("VALID-2024-ST", "SIGNATURE-ST-2024");
    }
}