public class arquero implements personaje {
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String arma;

    public arquero() {
        this.vida = 80;
        this.ataque = 18;
        this.defensa = 6;
        this.arma = "Arco largo";
    }

    @Override
    public void mostrarAtributos() {
        System.out.println("=== ARQUERO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defensa: " + defensa);
        System.out.println("Arma: " + arma);
    }

    @Override
    public String getTipo() {
        return "Arquero";
    }
}
