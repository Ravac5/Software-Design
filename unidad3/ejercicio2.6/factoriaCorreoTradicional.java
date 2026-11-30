class factoriaCorreoTradicional extends factoradiaEnvio {
    @Override
    public servicioEnvio crearServicioEnvio() {
        System.out.println("Factory: Creando servicio de Correo Tradicional...");
        return new correoTradicional();
    }
}