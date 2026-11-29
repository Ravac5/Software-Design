public class boton implements componentegrafico {
    private final String estilo;

    public boton(String estilo) {
        this.estilo = estilo;
    }

    @Override
    public void renderizar() {
        System.out.println("Renderizando botón estilo: " + estilo);
        System.out.println("  [BOTÓN con efectos visuales " + estilo + "]");
    }

    @Override
    public void manejarEvento(String evento) {
        System.out.println("Evento en botón estilo " + estilo + ": " + evento);
    }

    @Override
    public String getEstilo() {
        return estilo;
    }
}
