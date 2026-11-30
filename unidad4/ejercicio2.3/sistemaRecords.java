public class sistemaRecords implements observadorPuntuacion {
    private int recordActual = 0;
    private int actualizaciones = 0;

    @Override
    public void actualizar(int puntuacion, int puntosGanados, String motivo) {
        actualizaciones++;

        if (puntuacion > recordActual) {
            recordActual = puntuacion;
            System.out.println("Registro de récords: ¡nuevo récord de " + recordActual
                    + " puntos! (actualización #" + actualizaciones + ")");
        } else {
            System.out.println("Registro de récords: puntuación " + puntuacion
                    + " registrada; récord actual = " + recordActual
                    + " (actualización #" + actualizaciones + ")");
        }
    }
}
