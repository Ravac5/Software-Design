public class subsistemaPrevencionLavado implements observadorRegulatorio {
    @Override
    public String getNombreEntidad() {
        return "Subsistema de Prevención de Lavado de Dinero";
    }

    @Override
    public void procesar(eventoRiesgo evento) {
        System.out.println("[PLD] Analizando cuenta " + evento.getCuentaId()
                + " (" + evento.getTitular() + "): " + evento.getNivelAnterior()
                + " -> " + evento.getNivelNuevo()
                + ". Generando alertas de cumplimiento.");
    }
}
