class ejercicio2_6main {
    public static void main(String[] args) {
        System.out.println("=== Factoría de Métodos de Envío Logístico ===\n");

        // Ejemplo 1: Envío nacional con correo tradicional
        factoradiaEnvio factory1 = new factoriaCorreoTradicional();
        servicioEnvio envio1 = factory1.crearServicioEnvio();
        if (factory1.validarDestino("México", "14000")) {
            double costo1 = envio1.calcularCosto(2.0, 100.0);
            System.out.println("Costo envío tradicional: $" + costo1);
            System.out.println("Tiempo: " + envio1.getTiempoEntrega());
        }
        System.out.println();

        // Ejemplo 2: Envío urgente expreso
        factoradiaEnvio factory2 = new factoriaEnvioExpreso();
        servicioEnvio envio2 = factory2.crearServicioEnvio();
        if (factory2.validarDestino("Estados Unidos", "90210")) {
            double costo2 = envio2.calcularCosto(1.5, 50.0);
            System.out.println("Costo envío expreso: $" + costo2);
            System.out.println("Tiempo: " + envio2.getTiempoEntrega());
        }
        System.out.println();

        // Ejemplo 3: Retiro en sucursal
        factoradiaEnvio factory3 = new factoriaRetiroSucursal();
        servicioEnvio envio3 = factory3.crearServicioEnvio();
        if (factory3.validarDestino("México", "06000")) {
            double costo3 = envio3.calcularCosto(3.0, 0.0); // Distancia 0 para retiro
            System.out.println("Costo retiro en sucursal: $" + costo3);
            System.out.println("Tiempo: " + envio3.getTiempoEntrega());
        }
    }
}