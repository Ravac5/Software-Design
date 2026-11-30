public class servicioConserjeria implements observadorHumo {
    @Override
    public void alertar(String idSensor, String ubicacion, int nivelHumo) {
        System.out.println("Conserjería: notificando al personal de guardia sobre la emergencia en "
                + ubicacion + " (sensor " + idSensor + ")");
    }
}
