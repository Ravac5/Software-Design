class factoriaEnvioExpreso extends factoriaEnvio {
    @Override
    public servicioEnvio crearServicioEnvio() {
        System.out.println("Factory: Creando servicio de Envío Expreso...");
        return new servicioEnvioExpreso();
    }
}