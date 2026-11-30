import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class canal {
    private final String id;
    private final String nombreCreador;
    // Lista segura ante modificaciones durante la notificación.
    private final List<observadorCanal> suscriptores = new CopyOnWriteArrayList<>();

    public canal(String id, String nombreCreador) {
        this.id = id;
        this.nombreCreador = nombreCreador;
    }

    public String getId() {
        return id;
    }

    public String getNombreCreador() {
        return nombreCreador;
    }

    public void suscribir(observadorCanal o) {
        if (o != null && !suscriptores.contains(o)) {
            suscriptores.add(o);
            System.out.println("Usuario suscrito al canal [" + id + "] " + nombreCreador + ".");
        }
    }

    public void cancelarSuscripcion(observadorCanal o) {
        if (suscriptores.remove(o)) {
            System.out.println("Suscripción cancelada en canal [" + id + "] " + nombreCreador + ".");
        }
    }

    public void publicar(video videoPublicado) {
        System.out.println("\nCanal [" + id + "] publicó: \"" + videoPublicado.getTitulo()
                + "\" (" + videoPublicado.getDuracionMinutos() + " min). Notificando suscriptores...");
        for (observadorCanal o : suscriptores) {
            o.recibir(videoPublicado);
        }
    }
}
