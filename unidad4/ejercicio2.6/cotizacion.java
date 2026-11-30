public class cotizacion {
    private final String divisa;
    private final double valorAnterior;
    private final double valorActual;
    private final double diferenciaPorcentual;

    public cotizacion(String divisa, double valorAnterior, double valorActual, double diferenciaPorcentual) {
        this.divisa = divisa;
        this.valorAnterior = valorAnterior;
        this.valorActual = valorActual;
        this.diferenciaPorcentual = diferenciaPorcentual;
    }

    public String getDivisa() {
        return divisa;
    }

    public double getValorAnterior() {
        return valorAnterior;
    }

    public double getValorActual() {
        return valorActual;
    }

    public double getDiferenciaPorcentual() {
        return diferenciaPorcentual;
    }
}
