public class persianaMotorizada implements observadorLuz {
    private final String ubicacion;
    private int porcentajeCierre;

    public persianaMotorizada(String ubicacion) {
        this.ubicacion = ubicacion;
        this.porcentajeCierre = 0;
    }

    @Override
    public void actualizar(int nivelLuminosidad) {
        int nuevoCierre;
        if (nivelLuminosidad >= 70) {
            nuevoCierre = 100;
        } else if (nivelLuminosidad >= 40) {
            nuevoCierre = 50;
        } else {
            nuevoCierre = 0;
        }

        if (nuevoCierre == porcentajeCierre) {
            System.out.println("Persiana [" + ubicacion + "]: sin cambios, cierre al "
                    + porcentajeCierre + "% (luz " + nivelLuminosidad + "%).");
            return;
        }

        porcentajeCierre = nuevoCierre;
        String accion;
        if (porcentajeCierre == 100) {
            accion = "cierre completo automático";
        } else if (porcentajeCierre == 50) {
            accion = "cierre parcial automático";
        } else {
            accion = "apertura completa automática";
        }
        System.out.println("Persiana [" + ubicacion + "]: " + accion
                + " (cierre " + porcentajeCierre + "%, luz " + nivelLuminosidad + "%).");
    }
}
