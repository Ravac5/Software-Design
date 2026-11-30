public class ejercicio2_9main {
    public static void main(String[] args) {
        System.out.println("=== Motor Asíncrono de Eventos para Monitoreo de Servidores ===\n");

        busEventos bus = new busEventos();

        servicioEscaladoAutomatico escalado = new servicioEscaladoAutomatico();
        servicioLimpiezaMemoria limpieza = new servicioLimpiezaMemoria();
        servicioRespaldoEmergencia respaldo = new servicioRespaldoEmergencia();
        servicioAuditoriaInestable auditoriaInestable = new servicioAuditoriaInestable();

        System.out.println("--- Registro de suscriptores por categoría ---");
        bus.suscribir(tipoAlerta.CPU_ALTA, auditoriaInestable);
        bus.suscribir(tipoAlerta.CPU_ALTA, escalado);
        bus.suscribir(tipoAlerta.MEMORIA_INSUFICIENTE, limpieza);
        bus.suscribir(tipoAlerta.FALLO_DISCO, respaldo);
        bus.suscribir(tipoAlerta.FALLO_DISCO, escalado);

        System.out.println("\n--- Publicación de eventos ---");
        bus.publicar(new eventoSistema(
                tipoAlerta.CPU_ALTA,
                severidad.CRITICA,
                "srv-app-01",
                "Uso de CPU al 95% durante 3 minutos"));

        bus.publicar(new eventoSistema(
                tipoAlerta.MEMORIA_INSUFICIENTE,
                severidad.ADVERTENCIA,
                "srv-db-02",
                "Memoria disponible por debajo del 10%"));

        bus.publicar(new eventoSistema(
                tipoAlerta.FALLO_DISCO,
                severidad.CRITICA,
                "srv-storage-03",
                "Sectores defectuosos detectados en disco principal"));

        bus.esperar();

        System.out.println("\n--- Desuscripción y nuevo evento ---");
        bus.desuscribir(tipoAlerta.FALLO_DISCO, escalado);
        bus.publicar(new eventoSistema(
                tipoAlerta.FALLO_DISCO,
                severidad.ADVERTENCIA,
                "srv-storage-03",
                "Latencia de disco elevada en volumen secundario"));

        bus.cerrar();
        System.out.println("\n=== Fin de la demostración ===");
    }
}
