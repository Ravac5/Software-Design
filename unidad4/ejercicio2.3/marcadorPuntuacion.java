public class marcadorPuntuacion extends sujetoPuntuacion {
    private int puntuacion;

    public int getPuntuacion() {
        return puntuacion;
    }

    public void sumarPuntos(int puntos, String motivo) {
        if (puntos <= 0) {
            System.out.println("Actualización rechazada: los puntos deben ser mayores que cero.");
            return;
        }

        puntuacion += puntos;
        System.out.println("\nMarcador: +" + puntos + " puntos por " + motivo
                + " | puntuación actual: " + puntuacion);

        notificarPuntuacion(puntuacion, puntos, motivo);
    }
}
