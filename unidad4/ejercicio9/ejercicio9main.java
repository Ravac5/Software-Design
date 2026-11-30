import java.util.HashMap;
import java.util.Map;

public class ejercicio9main {
    public static void main(String[] args) {
        System.out.println("=== Motor Avanzado de Eventos para Microservicios ===\n");

        busEventos bus = new busEventos();

        servicioAuditoria auditoria = new servicioAuditoria();
        servicioNotificaciones notificaciones = new servicioNotificaciones();
        servicioFacturacion facturacion = new servicioFacturacion();
        servicioMonitoreo monitoreo = new servicioMonitoreo();

        bus.suscribir(tiposEvento.USUARIO_REGISTRADO, auditoria);
        bus.suscribir(tiposEvento.USUARIO_REGISTRADO, monitoreo);
        bus.suscribir(tiposEvento.USUARIO_REGISTRADO, notificaciones);

        bus.suscribir(tiposEvento.PAGO_APROBADO, auditoria);
        bus.suscribir(tiposEvento.PAGO_APROBADO, monitoreo);
        bus.suscribir(tiposEvento.PAGO_APROBADO, facturacion);

        bus.publicar(new evento(tiposEvento.USUARIO_REGISTRADO,
                datos("usuarioId", 101, "nombre", "Ana Torres")));

        bus.publicar(new evento(tiposEvento.PAGO_APROBADO,
                datos("pagoId", 5001, "monto", 250.00)));

        System.out.println("\n--- Se desuscribe el servicio de notificaciones ---");
        bus.desuscribir(tiposEvento.USUARIO_REGISTRADO, notificaciones);

        bus.publicar(new evento(tiposEvento.USUARIO_REGISTRADO,
                datos("usuarioId", 102, "nombre", "Luis Pérez")));

        System.out.println("\n--- Evento sin suscriptores ---");
        bus.publicar(new evento("EventoDesconocido", datos("origen", "prueba")));

        System.out.println("\n=== Fin de la demostración ===");
    }

    private static Map<String, Object> datos(Object... pares) {
        Map<String, Object> mapa = new HashMap<>();
        for (int i = 0; i + 1 < pares.length; i += 2) {
            mapa.put((String) pares[i], pares[i + 1]);
        }
        return mapa;
    }
}
