public class factoriamovilminimalista extends factorialografico {
    @Override
    public boton crearBoton() {
        System.out.println("Factory: Creando botón estilo Minimalista Móvil");
        return new boton("Minimalista Móvil");
    }

    @Override
    public campodetexto crearCampoTexto() {
        System.out.println("Factory: Creando campo de texto estilo Minimalista Móvil");
        return new campodetexto("Minimalista Móvil");
    }
}
