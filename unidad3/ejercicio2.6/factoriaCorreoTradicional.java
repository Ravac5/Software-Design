class factoriaCorreoTradicional extends factoriaEnvio {
    @Override
    public servicioEnvio crearServicioEnvio() {
        System.out.println("Factory: Creando servicio de Correo Tradicional...");
        return new servicioCorreoTradicional();
    }
}