public class iconoBarraHerramientas implements observadorRed {
    @Override
    public void actualizar(estadoRed estado) {
        String icono;
        switch (estado) {
            case CONECTADO:
                icono = "🟢";
                break;
            case INTERMITENTE:
                icono = "🟡";
                break;
            default:
                icono = "🔴";
                break;
        }
        System.out.println("Icono de barra de herramientas: " + icono + " (" + estado + ")");
    }
}
