public class guerrero implements personaje {
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String arma;

    public guerrero() {
        this.vida = 100;
        this.ataque = 15;
        this.defensa = 8;
        this.arma = "Espada de acero";
    }

    @Override
    public void mostrarAtributos() {
        System.out.println("=== GUERRERO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defensa: " + defensa);
        System.out.println("Arma: " + arma);
    }

    @Override
    public String getTipo() {
        return "Guerrero";
    }
}
