public class factorosescritoriooscuro extends factorialografico {
    @Override
    public boton crearBoton() {
        System.out.println("Factory: Creando botón estilo Escritorio Oscuro");
        return new boton("Escritorio Oscuro");
    }

    @Override
    public campodetexto crearCampoTexto() {
        System.out.println("Factory: Creando campo de texto estilo Escritorio Oscuro");
        return new campodetexto("Escritorio Oscuro");
    }
}
