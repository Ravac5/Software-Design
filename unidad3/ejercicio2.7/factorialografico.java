public abstract class factorialografico {
    public abstract boton crearBotón();

    public abstract campoTexto crearCampoTexto();

    public void renderizarComponente(boton b) {
        System.out.println("Renderizando componente de interfaz:");
        b.renderizar();
    }

    public void renderizarComponente(campoTexto c) {
        System.out.println("Renderizando componente de interfaz:");
        c.renderizar();
    }
}