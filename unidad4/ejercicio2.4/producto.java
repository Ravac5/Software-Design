public class producto extends sujetoPrecio {
    private final String nombre;
    private double precioActual;

    public producto(String nombre, double precioInicial) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (precioInicial <= 0) {
            throw new IllegalArgumentException("El precio inicial debe ser mayor que cero.");
        }
        this.nombre = nombre;
        this.precioActual = precioInicial;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioActual() {
        return precioActual;
    }

    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio <= 0) {
            System.out.println("Actualización rechazada para " + nombre
                    + ": el precio debe ser mayor que cero.");
            return;
        }

        if (nuevoPrecio == precioActual) {
            System.out.println("Sin cambios para " + nombre + ": el precio ya es $"
                    + String.format("%.2f", precioActual) + ".");
            return;
        }

        double precioAnterior = precioActual;
        precioActual = nuevoPrecio;

        System.out.println("\nCatálogo: " + nombre + " cambió de $"
                + String.format("%.2f", precioAnterior) + " a $"
                + String.format("%.2f", precioActual) + ".");

        if (nuevoPrecio < precioAnterior) {
            double porcentajeRebaja = ((precioAnterior - nuevoPrecio) / precioAnterior) * 100;
            System.out.println("Se detectó una rebaja del "
                    + String.format("%.2f", porcentajeRebaja) + "%. Notificando canales vinculados...");
            notificarObservadores(nombre, precioAnterior, nuevoPrecio, porcentajeRebaja);
        } else {
            System.out.println("El precio aumentó. No se envían alertas de rebaja.");
        }
    }
}
