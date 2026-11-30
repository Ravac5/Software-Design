class factoriaRetiroSucursal extends factoradiaEnvio {
    @Override
    public servicioEnvio crearServicioEnvio() {
        System.out.println("Factory: Creando opción de Retiro en Sucursal...");
        return new retiroSucursal();
    }
}