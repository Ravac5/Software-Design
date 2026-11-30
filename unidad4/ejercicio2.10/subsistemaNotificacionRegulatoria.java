public class subsistemaNotificacionRegulatoria implements observadorRegulatorio {
    private boolean disponible;

    public subsistemaNotificacionRegulatoria(boolean disponible) {
        this.disponible = disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String getNombreEntidad() {
        return "Subsistema de Notificación a Organismos Regulatorios";
    }

    @Override
    public void procesar(eventoRiesgo evento) throws Exception {
        if (!disponible) {
            throw new Exception("Canal internacional no disponible para notificación regulatoria");
        }
        System.out.println("[Regulatorio] Notificando a organismos internacionales sobre cuenta "
                + evento.getCuentaId() + ": nivel " + evento.getNivelNuevo()
                + ". Reporte enviado.");
    }
}
