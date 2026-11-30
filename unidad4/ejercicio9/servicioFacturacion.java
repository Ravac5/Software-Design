public class servicioFacturacion implements observadorEvento {
    @Override
    public void manejar(evento evento) {
        System.out.println("Facturación: generando comprobante para el pago " + evento.get("pagoId")
                + " por $" + evento.get("monto"));
    }
}
