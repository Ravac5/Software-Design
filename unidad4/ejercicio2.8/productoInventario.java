public class productoInventario extends sujetoInventario {
    private final String codigo;
    private final String nombre;
    private int stock;

    public productoInventario(String codigo, String nombre, int stockInicial) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del producto no puede estar vacío.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (stockInicial < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }
        this.codigo = codigo.trim().toUpperCase();
        this.nombre = nombre;
        this.stock = stockInicial;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public void agregarStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Operación rechazada: la cantidad a agregar debe ser mayor que cero.");
            return;
        }
        modificarStock(stock + cantidad, "INGRESO");
    }

    public void retirarStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Operación rechazada: la cantidad a retirar debe ser mayor que cero.");
            return;
        }
        if (cantidad > stock) {
            System.out.println("Operación rechazada: stock insuficiente para " + nombre
                    + " (stock actual: " + stock + ", solicitado: " + cantidad + ").");
            return;
        }
        modificarStock(stock - cantidad, "EGRESO");
    }

    private void modificarStock(int nuevoStock, String operacion) {
        int stockAnterior = stock;
        stock = nuevoStock;

        System.out.println("\nInventario: " + nombre + " [" + codigo + "] "
                + operacion + " | stock " + stockAnterior + " -> " + stock);

        eventoInventario evento = new eventoInventario(codigo, nombre, stockAnterior, stock, operacion);
        notificarObservadores(evento);
    }
}
