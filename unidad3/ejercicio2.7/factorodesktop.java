public class factorodesktop extends factorialografico {
    @Override
    public boton crearBotón() {
        System.out.println("Factory: Creando botón estilo Escritorio");
        return new boton("Escritorio");
    }

    @Override
    public campoTexto crearCampoTexto() {
        System.out.println("Factory: Creando campo de texto estilo Escritorio");
        return new campoTexto("Escritorio");
    }
}