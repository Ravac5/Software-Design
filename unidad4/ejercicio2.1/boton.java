public class boton extends sujetoBoton {
    private final String nombre;

    public boton(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void simularClic() {
        System.out.println("\n[Botón] Se simuló un clic en '" + nombre + "'");
        notificarClic(nombre);
    }
}
