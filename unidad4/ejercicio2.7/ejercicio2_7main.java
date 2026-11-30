public class ejercicio2_7main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Suscripción a Canales de Video Streaming ===\n");

        gestorCanales gestor = new gestorCanales();

        System.out.println("--- Registro de canales ---");
        gestor.registrarCanal("TEC01", "TecnoMundo");
        gestor.registrarCanal("COC01", "Cocina Fácil");

        usuario ana = new usuario("Ana");
        usuario luis = new usuario("Luis");
        usuario marta = new usuario("Marta");

        System.out.println("\n--- Suscripciones ---");
        gestor.suscribir("TEC01", ana);
        gestor.suscribir("TEC01", luis);
        gestor.suscribir("COC01", ana);
        gestor.suscribir("COC01", marta);

        System.out.println("\n--- Publicación en canal TEC01 (solo suscriptores de TEC01) ---");
        gestor.publicarVideo("TEC01", "Review de notebooks 2026", 15);

        System.out.println("\n--- Publicación en canal COC01 (solo suscriptores de COC01) ---");
        gestor.publicarVideo("COC01", "Pasta casera en 20 minutos", 12);

        System.out.println("\n--- Ana cancela su suscripción a TEC01 ---");
        gestor.cancelarSuscripcion("TEC01", ana);

        System.out.println("\n--- Nueva publicación en TEC01 ---");
        gestor.publicarVideo("TEC01", "Comparativa de monitores", 18);

        System.out.println("\n--- Intento de publicar en canal inexistente ---");
        gestor.publicarVideo("MUS01", "Nuevo single", 3);

        System.out.println("\n=== Fin de la demostración ===");
    }
}
