public class ejercicio2_1main {
    public static void main(String[] args) {
        System.out.println("=== Notificador de Clic en Botón de Interfaz ===\n");

        boton botonGuardar = new boton("Guardar");

        ventanaPrincipal ventana = new ventanaPrincipal();
        registroClics registro = new registroClics();

        botonGuardar.registrarObservador(ventana);
        botonGuardar.registrarObservador(registro);

        botonGuardar.simularClic();
        botonGuardar.simularClic();

        System.out.println("\n--- Se elimina el registro de clics ---");
        botonGuardar.eliminarObservador(registro);
        botonGuardar.simularClic();

        System.out.println("\n=== Fin de la demostración ===");
    }
}
