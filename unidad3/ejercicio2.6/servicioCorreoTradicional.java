class servicioCorreoTradicional implements servicioEnvio {
    @Override
    public double calcularCosto(double peso, double distancia) {
        double base = 5.0;
        double pesoAdicional = peso * 0.5;
        double distanciaAdicional = distancia * 0.1;
        return base + pesoAdicional + distanciaAdicional;
    }

    @Override
    public String getTiempoEntrega() {
        return "5-7 días hábiles";
    }
}