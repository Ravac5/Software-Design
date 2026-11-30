public class ejercicio1main {
    public static void main(String[] args) {
        System.out.println("=== Generador Básico de Perfiles de Usuario ===\n");

        // Cliente: solicita la creación de perfiles indicando el tipo deseado
        // a la estructura creadora, sin conocer las clases concretas.

        fabricaPerfiles factoryEstudiante = new fabricaEstudiante();
        perfil p1 = factoryEstudiante.crearPerfil();
        System.out.println("Perfil creado: " + p1.getRol());
        System.out.println("Permisos: " + p1.getPermisos());
        System.out.println();

        fabricaPerfiles factoryDocente = new fabricaDocente();
        perfil p2 = factoryDocente.crearPerfil();
        System.out.println("Perfil creado: " + p2.getRol());
        System.out.println("Permisos: " + p2.getPermisos());
        System.out.println();

        // Verificación por identidad
        System.out.println("Mismos tipos de perfil distinto instancia: " + (p1.getRol().equals("Estudiante") && p2.getRol().equals("Docente")));
        System.out.println("==============================================");
    }
}