class servicioEnvioExpreso implements servicioEnvio {
    @Override
    public double calcularCosto(double peso, double distancia) {
        double base = 15.0;
        double pesoAdicional = peso * 2.0;
        double distanciaAdicional = distancia * 0.2;
        return base + pesoAdicional + distanciaAdicional;
    }

    @Override
    public String getTiempoEntrega() {
        return "1-2 días hábiles";
    }
}