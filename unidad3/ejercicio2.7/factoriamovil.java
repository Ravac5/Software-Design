public class factoriamovil extends factorialografico {
    @Override
    public boton crearBotón() {
        System.out.println("Factory: Creando botón estilo Móvil");
        return new boton("Móvil");
    }

    @Override
    public campoTexto crearCampoTexto() {
        System.out.println("Factory: Creando campo de texto estilo Móvil");
        return new campoTexto("Móvil");
    }
}