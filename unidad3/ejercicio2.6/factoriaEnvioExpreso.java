class factoriaEnvioExpreso extends factoradiaEnvio {
    @Override
    public servicioEnvio crearServicioEnvio() {
        System.out.println("Factory: Creando servicio de Envío Expreso...");
        return new envioExpreso();
    }
}