public class ejercicio5main {
    public static void main(String[] args) {
        System.out.println("=== Creando Personajes para Videojuego Rol ===\n");

        fabricaPersonaje GuerreroFactory = new guerreroFactory();
        personaje p1 = GuerreroFactory.crearPersonaje();
        GuerreroFactory.asignarArmaInicial();
        p1.mostrarAtributos();
        System.out.println();

        fabricaPersonaje MagoFactory = new magoFactory();
        personaje p2 = MagoFactory.crearPersonaje();
        MagoFactory.asignarArmaInicial();
        p2.mostrarAtributos();
        System.out.println();

        fabricaPersonaje ArqueroFactory = new arqueroFactory();
        personaje p3 = ArqueroFactory.crearPersonaje();
        ArqueroFactory.asignarArmaInicial();
        p3.mostrarAtributos();
    }
}
