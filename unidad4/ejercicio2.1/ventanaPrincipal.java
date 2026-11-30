public class ventanaPrincipal implements observadorClic {
    @Override
    public void alHacerClic(String nombreBoton) {
        System.out.println("Ventana Principal: manejando el clic del botón '" + nombreBoton + "'");
    }
}
