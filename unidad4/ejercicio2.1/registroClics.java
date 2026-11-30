public class registroClics implements observadorClic {
    private int totalClics = 0;

    @Override
    public void alHacerClic(String nombreBoton) {
        totalClics++;
        System.out.println("Registro de clics: evento #" + totalClics + " del botón '" + nombreBoton + "'");
    }
}
