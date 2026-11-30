public class ejercicio7main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Suscripción a Canales de Noticias Digitales ===\n");

        gestorPublicaciones portal = new gestorPublicaciones();

        lector ana = new lector("Ana");
        lector luis = new lector("Luis");
        lector marta = new lector("Marta");

        portal.suscribir(categoriaNoticia.TECNOLOGIA, ana);
        portal.suscribir(categoriaNoticia.TECNOLOGIA, luis);
        portal.suscribir(categoriaNoticia.DEPORTES, luis);
        portal.suscribir(categoriaNoticia.DEPORTES, marta);
        portal.suscribir(categoriaNoticia.ECONOMIA, marta);

        portal.publicar(new noticia("Nueva IA generativa", categoriaNoticia.TECNOLOGIA, "Redacción Tech"));
        portal.publicar(new noticia("Final de la liga", categoriaNoticia.DEPORTES, "Redacción Deportes"));
        portal.publicar(new noticia("Sube la inflación", categoriaNoticia.ECONOMIA, "Redacción Economía"));

        System.out.println("\n--- Ana cancela su suscripción a Tecnología ---");
        portal.desuscribir(categoriaNoticia.TECNOLOGIA, ana);

        System.out.println("\n--- Marta cancela su suscripción a Deportes ---");
        portal.desuscribir(categoriaNoticia.DEPORTES, marta);

        portal.publicar(new noticia("Nuevo chip cuántico", categoriaNoticia.TECNOLOGIA, "Redacción Tech"));
        portal.publicar(new noticia("Copa nacional", categoriaNoticia.DEPORTES, "Redacción Deportes"));

        System.out.println("\n--- Marta cancela su suscripción a Economía ---");
        portal.desuscribir(categoriaNoticia.ECONOMIA, marta);

        portal.publicar(new noticia("Baja el desempleo", categoriaNoticia.ECONOMIA, "Redacción Economía"));

        System.out.println("\n=== Fin de la demostración ===");
    }
}
