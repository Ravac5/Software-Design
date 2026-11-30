public class ejercicio2_2main {
    public static void main(String[] args) {
        System.out.println("=== Creador de Conexiones a Repositorios de Archivos ===\n");

        // Cliente: solicita el tipo de almacenamiento deseado
        // La fábrica crea la instancia adecuada sin exponer la lógica de creación

        creadorAlmacenamiento creadorLocal = new creadorAlmacenamientoLocal();
        almacenamiento almacenLocal = creadorLocal.crearAlmacenamiento();
        System.out.println();
        almacenLocal.guardar("foto.jpg", "datos de la imagen");
        System.out.println("Recuperado: " + almacenLocal.recuperar("foto.jpg"));
        System.out.println();

        creadorAlmacenamiento creadorNube = new creadorAlmacenamientoNube();
        almacenamiento almacenNube = creadorNube.crearAlmacenamiento();
        System.out.println();
        almacenNube.guardar("documento.pdf", "datos del documento");
        System.out.println("Recuperado: " + almacenNube.recuperar("documento.pdf"));
        System.out.println();

        // Verificación
        System.out.println("Mismos comportamientos: "
                + (almacenLocal.getClass() == almacenNube.getClass()));
        System.out.println("================================================");
    }
}