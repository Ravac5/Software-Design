public class luzInterior implements observadorLuz {
    private final String ubicacion;
    private int intensidad;

    public luzInterior(String ubicacion) {
        this.ubicacion = ubicacion;
        this.intensidad = 100;
    }

    @Override
    public void actualizar(int nivelLuminosidad) {
        int nuevaIntensidad;
        if (nivelLuminosidad >= 70) {
            nuevaIntensidad = 20;
        } else if (nivelLuminosidad >= 40) {
            nuevaIntensidad = 60;
        } else {
            nuevaIntensidad = 100;
        }

        if (nuevaIntensidad == intensidad) {
            System.out.println("Luz interior [" + ubicacion + "]: sin cambios, intensidad al "
                    + intensidad + "% (luz " + nivelLuminosidad + "%).");
            return;
        }

        intensidad = nuevaIntensidad;
        String accion;
        if (intensidad == 20) {
            accion = "atenuación automática";
        } else if (intensidad == 60) {
            accion = "ajuste intermedio automático";
        } else {
            accion = "encendido a máxima intensidad";
        }
        System.out.println("Luz interior [" + ubicacion + "]: " + accion
                + " (intensidad " + intensidad + "%, luz " + nivelLuminosidad + "%).");
    }
}
