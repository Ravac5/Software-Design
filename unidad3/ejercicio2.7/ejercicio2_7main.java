public class ejercicio2_7main {
    public static void main(String[] args) {
        System.out.println("=== Generador de Componentes de Interfaz Gráfica Minimalista ===\n");

        // Usuario selecciona el modo de pantalla
        String modoSeleccionado = "Escritorio"; // o "Móvil"

        factorialografico factory;
        if (modoSeleccionado.equals("Móvil")) {
            factory = new factoriamovil();
            System.out.println("Modo activado: Móvil\n");
        } else {
            factory = new factorodesktop();
            System.out.println("Modo activado: Escritorio\n");
        }

        // La fábrica crea elementos coherentes del mismo estilo
        boton b = factory.crearBotón();
        campoTexto c = factory.crearCampoTexto();

        System.out.println("\n=== Coordinación de componentes ===");
        System.out.println("Componente 1 - Tipo: " + b.getEstilo());
        b.manejarEvento("CLICK");
        b.renderizar();

        System.out.println("\nComponente 2 - Tipo: " + c.getEstilo());
        c.manejarEvento("ESCRIBIR: Hola Mundo");
        c.renderizar();

        // Validación de coherencia
        System.out.println("\n=== Validación de coherencia ===");
        boolean estilosCompatibles = b.getEstilo().equals(c.getEstilo());
        System.out.println("Componentes con mismo estilo: " + estilosCompatibles);
        System.out.println("============================================");
    }
}