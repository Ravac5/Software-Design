public class campoTexto implements componenteGrafico {
    private final String estilo;

    public campoTexto(String estilo) {
        this.estilo = estilo;
    }

    @Override
    public void renderizar() {
        System.out.println("Renderizando campo de texto estilo: " + estilo);
        System.out.println("  [CAMPO TEXTO con diseño " + estilo + "]");
    }

    @Override
    public void manejarEvento(String evento) {
        System.out.println("Evento en campo de texto estilo " + estilo + ": " + evento);
    }

    @Override
    public String getEstilo() {
        return estilo;
    }
}