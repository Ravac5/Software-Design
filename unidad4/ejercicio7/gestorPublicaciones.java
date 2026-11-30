import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class gestorPublicaciones {
    private final Map<categoriaNoticia, List<observadorNoticias>> suscriptores = new ConcurrentHashMap<>();

    public void suscribir(categoriaNoticia categoria, observadorNoticias o) {
        if (categoria == null || o == null) {
            return;
        }
        List<observadorNoticias> lista = suscriptores.computeIfAbsent(
                categoria, clave -> new CopyOnWriteArrayList<>());
        if (!lista.contains(o)) {
            lista.add(o);
            System.out.println("Suscripción: " + o + " -> " + categoria);
        }
    }

    public void desuscribir(categoriaNoticia categoria, observadorNoticias o) {
        if (categoria == null || o == null) {
            return;
        }
        List<observadorNoticias> lista = suscriptores.get(categoria);
        if (lista != null && lista.remove(o)) {
            System.out.println("Cancelación: " + o + " -> " + categoria);
        }
    }

    public void publicar(noticia noticia) {
        System.out.println("\nPublicando: [" + noticia.getCategoria() + "] " + noticia.getTitulo());

        List<observadorNoticias> lista = suscriptores.get(noticia.getCategoria());
        if (lista == null || lista.isEmpty()) {
            System.out.println("No hay suscriptores para la categoría " + noticia.getCategoria() + ".");
            return;
        }

        for (observadorNoticias o : lista) {
            o.recibir(noticia);
        }
    }
}
