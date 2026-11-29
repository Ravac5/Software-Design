public class arqueroFactory extends fabricaPersonaje {
    @Override
    public personaje crearPersonaje() {
        System.out.println("Fabricando Arquero...");
        return new arquero();
    }
}
