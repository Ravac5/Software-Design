import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class tarea {
    private final String id;
    private final String titulo;
    private estadoTarea estado;
    private final List<observadorTarea> observadores = new CopyOnWriteArrayList<>();

    public tarea(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.estado = estadoTarea.PENDIENTE;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public estadoTarea getEstado() {
        return estado;
    }

    public void suscribir(observadorTarea o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
            System.out.println("Observador suscrito: " + o.getClass().getSimpleName());
        }
    }

    public void desuscribir(observadorTarea o) {
        if (observadores.remove(o)) {
            System.out.println("Observador desuscrito: " + o.getClass().getSimpleName());
        }
    }

    public void cambiarEstado(estadoTarea nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado == estado) {
            return;
        }

        estadoTarea anterior = estado;
        estado = nuevoEstado;

        System.out.println("\nTarea '" + titulo + "': " + anterior + " -> " + nuevoEstado);
        eventoTarea evento = new eventoTarea(id, titulo, anterior, nuevoEstado);

        for (observadorTarea o : observadores) {
            o.actualizar(evento);
        }
    }
}
