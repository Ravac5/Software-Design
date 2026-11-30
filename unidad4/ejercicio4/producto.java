public class producto extends sujetoStock {
    private final String nombre;
    private final int stockMinimo;
    private int stock;

    public producto(String nombre, int stockInicial, int stockMinimo) {
        if (stockInicial < 0 || stockMinimo < 0) {
            throw new IllegalArgumentException("El stock y el minimo no pueden ser negativos.");
        }
        this.nombre = nombre;
        this.stock = stockInicial;
        this.stockMinimo = stockMinimo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public boolean vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Venta rechazada: la cantidad debe ser mayor que cero.");
            return false;
        }
        if (cantidad > stock) {
            System.out.println("Venta rechazada: solo hay " + stock + " unidades de '" + nombre + "'.");
            return false;
        }

        stock -= cantidad;
        String unidad = cantidad == 1 ? "unidad" : "unidades";
        System.out.println("Venta: " + cantidad + " " + unidad + " de '" + nombre + "' | stock restante: " + stock);

        if (stock < stockMinimo) {
            notificarObservadores(nombre, stock, stockMinimo);
        }
        return true;
    }

    public void reabastecer(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Reabastecimiento rechazado: la cantidad debe ser mayor que cero.");
            return;
        }
        stock += cantidad;
        String unidad = cantidad == 1 ? "unidad" : "unidades";
        System.out.println("Reabastecimiento: +" + cantidad + " " + unidad + " de '" + nombre + "' | stock actual: " + stock);
    }
}
