public class factoriaTituloFederal extends factoradiaTitulo {
    @Override
    public tituloPropiedad crearTitulo() {
        System.out.println("Enterprise Factory Federal: Creating federal title deed...");
        // En un escenario real, se obtendrían los datos del contexto
        return new tituloPropiedadFederal("VALID-2024-FED", "SIGNATURE-FED-2024");
    }
}