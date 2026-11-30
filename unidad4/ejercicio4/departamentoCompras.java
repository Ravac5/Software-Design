public class departamentoCompras implements observadorStock {
    @Override
    public void actualizar(String producto, int stockActual, int stockMinimo) {
        int cantidadSugerida = Math.max(stockMinimo * 2 - stockActual, 1);
        System.out.println("Compras: generando orden de reabastecimiento de " + cantidadSugerida
                + " unidades de '" + producto + "'");
    }
}
