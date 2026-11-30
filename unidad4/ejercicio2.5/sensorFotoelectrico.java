public class sensorFotoelectrico extends sujetoLuz {
    private final String ubicacion;
    private int nivelLuminosidad;

    public sensorFotoelectrico(String ubicacion, int nivelInicial) {
        if (ubicacion == null || ubicacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La ubicación del sensor no puede estar vacía.");
        }
        validarNivel(nivelInicial);
        this.ubicacion = ubicacion;
        this.nivelLuminosidad = nivelInicial;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getNivelLuminosidad() {
        return nivelLuminosidad;
    }

    public void actualizarLuminosidad(int nuevoNivel) {
        if (nuevoNivel < 0 || nuevoNivel > 100) {
            System.out.println("Actualización rechazada en sensor [" + ubicacion
                    + "]: el nivel debe estar entre 0 y 100. Valor recibido: " + nuevoNivel + ".");
            return;
        }

        if (nuevoNivel == nivelLuminosidad) {
            System.out.println("Sensor [" + ubicacion + "]: la luminosidad ya es "
                    + nivelLuminosidad + "%.");
            return;
        }

        nivelLuminosidad = nuevoNivel;
        System.out.println("\nSensor [" + ubicacion + "]: luminosidad exterior detectada = "
                + nivelLuminosidad + "%.");
        notificarObservadores(nivelLuminosidad);
    }

    private void validarNivel(int nivel) {
        if (nivel < 0 || nivel > 100) {
            throw new IllegalArgumentException(
                    "El nivel de luminosidad debe estar entre 0 y 100. Valor recibido: " + nivel);
        }
    }
}
