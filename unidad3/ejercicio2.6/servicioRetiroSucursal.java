class servicioRetiroSucursal implements servicioEnvio {
    @Override
    public double calcularCosto(double peso, double distancia) {
        double base = 2.0;
        if (peso > 5) {
            return base + (peso - 5) * 1.0;
        }
        return base;
    }

    @Override
    public String getTiempoEntrega() {
        return "Retiro en 24 horas";
    }
}