public class subsistemaAnalisisLegal implements observadorRegulatorio {
    @Override
    public String getNombreEntidad() {
        return "Subsistema de Análisis Legal";
    }

    @Override
    public void procesar(eventoRiesgo evento) {
        System.out.println("[Legal] Revisando implicancias regulatorias para cuenta "
                + evento.getCuentaId() + ": nuevo nivel " + evento.getNivelNuevo()
                + ". Expediente legal actualizado.");
    }
}
