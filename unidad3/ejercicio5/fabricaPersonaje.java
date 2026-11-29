public abstract class fabricaPersonaje {
    public abstract personaje crearPersonaje();

    public void asignarArmaInicial() {
        personaje p = crearPersonaje();
        System.out.println("Arma inicial asignada automáticamente para: " + p.getTipo());
    }
}
