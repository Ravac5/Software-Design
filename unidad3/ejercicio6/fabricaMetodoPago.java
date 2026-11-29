public abstract class fabricaMetodoPago {
    public abstract metodoPago crearMetodoPago();

    public boolean validarMonto(double monto, metodoPago metodo) {
        if (metodo == null) {
            System.out.println("Error: No se ha seleccionado un método de pago.");
            return false;
        }
        String resultado = metodo.procesarPago(monto);
        if (resultado.equals("FALLIDO")) {
            System.out.println("Validación fallida: El monto no cumple con los requisitos de la pasarela seleccionada.");
            return false;
        }
        System.out.println("Validación exitosa: El monto cumple con los requisitos de la pasarela.");
        return true;
    }
}
