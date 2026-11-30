public class sistemaMarketing implements observadorStock {
    @Override
    public void actualizar(String producto, int stockActual, int stockMinimo) {
        if (stockActual == 0) {
            System.out.println("Marketing: producto agotado, se pausa la campaña de '" + producto + "'");
        } else {
            System.out.println("Marketing: activando campaña de liquidación para '" + producto + "' ("
                    + stockActual + " unidades disponibles)");
        }
    }
}
