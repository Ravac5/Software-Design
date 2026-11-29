public class magoFactory extends fabricaPersonaje {
    @Override
    public personaje crearPersonaje() {
        System.out.println("Fabricando Mago...");
        return new mago();
    }
}
