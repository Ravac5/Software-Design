public class guerreroFactory extends fabricaPersonaje {
    @Override
    public personaje crearPersonaje() {
        System.out.println("Fabricando Guerrero...");
        return new guerrero();
    }
}
