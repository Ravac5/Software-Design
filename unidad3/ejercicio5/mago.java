public class mago implements personaje {
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String arma;

    public mago() {
        this.vida = 60;
        this.ataque = 20;
        this.defensa = 5;
        this.arma = "Bastón mágico";
    }

    @Override
    public void mostrarAtributos() {
        System.out.println("=== MAGO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defensa: " + defensa);
        System.out.println("Arma: " + arma);
    }

    @Override
    public String getTipo() {
        return "Mago";
    }
}
