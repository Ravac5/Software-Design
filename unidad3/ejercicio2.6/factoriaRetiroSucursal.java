class factoriaRetiroSucursal extends factoriaEnvio {
    @Override
    public servicioEnvio crearServicioEnvio() {
        System.out.println("Factory: Creando opción de Retiro en Sucursal...");
        return new servicioRetiroSucursal();
    }
}