import java.util.HashMap;
import java.util.Map;

public class gestorCanales {
    // Gestor de eventos indexado por identificador de emisor (canal).
    private final Map<String, canal> canales = new HashMap<>();

    public void registrarCanal(String canalId, String nombreCreador) {
        if (canalId == null || canalId.trim().isEmpty()) {
            System.out.println("Registro rechazado: el identificador del canal no puede estar vacío.");
            return;
        }
        String id = canalId.trim().toUpperCase();
        if (canales.containsKey(id)) {
            System.out.println("Registro rechazado: el canal [" + id + "] ya existe.");
            return;
        }
        canales.put(id, new canal(id, nombreCreador));
        System.out.println("Canal registrado: [" + id + "] " + nombreCreador + ".");
    }

    public void suscribir(String canalId, observadorCanal usuario) {
        canal c = obtenerCanal(canalId);
        if (c == null || usuario == null) {
            return;
        }
        c.suscribir(usuario);
    }

    public void cancelarSuscripcion(String canalId, observadorCanal usuario) {
        canal c = obtenerCanal(canalId);
        if (c == null || usuario == null) {
            return;
        }
        c.cancelarSuscripcion(usuario);
    }

    public void publicarVideo(String canalId, String titulo, int duracionMinutos) {
        canal c = obtenerCanal(canalId);
        if (c == null) {
            return;
        }
        if (titulo == null || titulo.trim().isEmpty() || duracionMinutos <= 0) {
            System.out.println("Publicación rechazada en canal [" + c.getId() + "]: datos de video inválidos.");
            return;
        }
        video nuevoVideo = new video(c.getId(), titulo, c.getNombreCreador(), duracionMinutos);
        c.publicar(nuevoVideo);
    }

    private canal obtenerCanal(String canalId) {
        if (canalId == null) {
            System.out.println("Operación rechazada: identificador de canal nulo.");
            return null;
        }
        canal c = canales.get(canalId.trim().toUpperCase());
        if (c == null) {
            System.out.println("Operación rechazada: el canal [" + canalId + "] no existe.");
        }
        return c;
    }
}
