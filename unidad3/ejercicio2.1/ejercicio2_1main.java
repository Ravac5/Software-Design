public class ejercicio2_1main {
    public static void main(String[] args) {
        System.out.println("=== Generador Básico de Perfiles de Usuario ===\n");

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

        System.out.println("Mismos tipos de perfil distinta instancia: " + (p1.getRol().equals("Estudiante") && p2.getRol().equals("Docente")));
        System.out.println("==============================================");
    }
}