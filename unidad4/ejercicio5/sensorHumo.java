public class sensorHumo extends sujetoSensor {
    private final String id;
    private final String ubicacion;
    private final int umbral;

    public sensorHumo(String id, String ubicacion, int umbral) {
        this.id = id;
        this.ubicacion = ubicacion;
        this.umbral = umbral;
    }

    public String getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getUmbral() {
        return umbral;
    }

    public void detectarHumo(int nivelHumo) {
        System.out.println("\nSensor " + id + " (" + ubicacion + "): nivel de humo = " + nivelHumo
                + " | umbral = " + umbral);

        if (nivelHumo >= umbral) {
            System.out.println("¡EMERGENCIA! Se envía señal con ubicación exacta: " + ubicacion);
            notificarEmergencia(id, ubicacion, nivelHumo);
        } else {
            System.out.println("Nivel por debajo del umbral. No se genera emergencia.");
        }
    }
}
