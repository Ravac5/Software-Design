public abstract class factorialografico {
    public abstract boton crearBoton();

    public abstract campodetexto crearCampoTexto();

    public void renderizarComponente(boton b) {
        System.out.println("Renderizando componente de interfaz:");
        b.renderizar();
    }

    public void renderizarComponente(campodetexto c) {
        System.out.println("Renderizando componente de interfaz:");
        c.renderizar();
    }
}
