public class pantallaJuego implements observadorPuntuacion {
    @Override
    public void actualizar(int puntuacion, int puntosGanados, String motivo) {
        System.out.println("Pantalla de juego: puntuación = " + puntuacion
                + " (+" + puntosGanados + " por " + motivo + ")");
    }
}
