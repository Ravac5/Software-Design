public class ejercicio8main {
    public static void main(String[] args) {
        System.out.println("=== Refactorización de Código Acoplado hacia el Patrón Observer ===\n");

        // Antes (diseño acoplado): la tarea llamaba directamente a los módulos.
        //
        // if (nuevoEstado == COMPLETADA) {
        //     moduloCorreo.enviarAviso(this);
        //     moduloEstadisticas.registrarCambio(this);
        // }
        //
        // Cualquier cambio en los receptores obligaba a modificar la clase tarea.

        // Después: la tarea solo notifica a su lista abstracta de observadores.
        tarea tarea = new tarea("T-100", "Migrar base de datos");

        moduloCorreo correo = new moduloCorreo();
        moduloEstadisticas estadisticas = new moduloEstadisticas();

        tarea.suscribir(correo);
        tarea.suscribir(estadisticas);

        tarea.cambiarEstado(estadoTarea.EN_PROGRESO);
        tarea.cambiarEstado(estadoTarea.COMPLETADA);

        System.out.println("\n--- Se desuscribe el módulo de correo ---");
        tarea.desuscribir(correo);
        tarea.cambiarEstado(estadoTarea.CANCELADA);

        System.out.println("\n=== Fin de la demostración ===");
    }
}
