public class centralAlarmas implements observadorHumo {
    @Override
    public void alertar(String idSensor, String ubicacion, int nivelHumo) {
        System.out.println("Central de Alarmas: sirena activada por " + idSensor
                + " en " + ubicacion + " (nivel " + nivelHumo + ")");
    }
}
