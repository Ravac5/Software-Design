import java.util.HashMap;
import java.util.Map;

public class plataformaCambio extends sujetoCotizacion {
    private final Map<String, Double> ultimasCotizaciones = new HashMap<>();

    public void actualizarCotizacion(String divisa, double nuevoValor) {
        if (divisa == null || divisa.trim().isEmpty()) {
            System.out.println("Actualización rechazada: la divisa no puede estar vacía.");
            return;
        }
        if (nuevoValor <= 0) {
            System.out.println("Actualización rechazada para " + divisa
                    + ": el valor de cotización debe ser mayor que cero.");
            return;
        }

        String clave = divisa.trim().toUpperCase();
        double valorAnterior = ultimasCotizaciones.containsKey(clave)
                ? ultimasCotizaciones.get(clave)
                : nuevoValor;

        double diferenciaPorcentual = valorAnterior == 0 ? 0
                : ((nuevoValor - valorAnterior) / valorAnterior) * 100;

        ultimasCotizaciones.put(clave, nuevoValor);

        cotizacion cotizacionActualizada = new cotizacion(clave, valorAnterior, nuevoValor, diferenciaPorcentual);

        String signo = diferenciaPorcentual > 0 ? "+" : "";
        System.out.println("\nPlataforma: " + clave + " actualizada de "
                + String.format("%.4f", valorAnterior) + " a "
                + String.format("%.4f", nuevoValor)
                + " (" + signo + String.format("%.2f", diferenciaPorcentual) + "%).");

        notificarObservadores(cotizacionActualizada);
    }

    public Double getUltimaCotizacion(String divisa) {
        if (divisa == null) {
            return null;
        }
        return ultimasCotizaciones.get(divisa.trim().toUpperCase());
    }
}
