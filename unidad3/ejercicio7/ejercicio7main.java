public class ejercicio7main {
    public static void main(String[] args) {
        System.out.println("=== Framework de Elementos de Interfaz Gráfica Adaptativa ===\n");

        // Usuario selecciona el sistema operativo/estilo visual
        String estiloSeleccionado = "Escritorio Oscuro"; // o "Minimalista Móvil"

        factorialografico factory;
        if (estiloSeleccionado.equals("Minimalista Móvil")) {
            factory = new factoriamovilminimalista();
            System.out.println("Modo activado: Minimalista Móvil\n");
        } else {
            factory = new factorosescritoriooscuro();
            System.out.println("Modo activado: Escritorio Oscuro\n");
        }

        // La fábrica crea elementos coherentes del mismo estilo
        boton b = factory.crearBoton();
        campodetexto c = factory.crearCampoTexto();

        System.out.println("\n=== Coordinación de componentes ===");
        System.out.println("Componente 1 - Tipo: " + b.getEstilo());
        b.manejarEvento("CLICK");
        b.renderizar();

        System.out.println("\nComponente 2 - Tipo: " + c.getEstilo());
        c.manejarEvento("ESCRIBIR: Hola Mundo");
        c.renderizar();

        // Validación de coherencia de estilos
        System.out.println("\n=== Validación de coherencia ===");
        boolean estilosCompatibles = b.getEstilo().equals(c.getEstilo());
        System.out.println("Componentes con mismo estilo: " + estilosCompatibles);
        System.out.println("============================================");
    }
}
