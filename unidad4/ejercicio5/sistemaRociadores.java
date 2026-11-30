public class sistemaRociadores implements observadorHumo {
    @Override
    public void alertar(String idSensor, String ubicacion, int nivelHumo) {
        System.out.println("Sistema de Rociadores: descarga de agua activada en " + ubicacion
                + " (sensor " + idSensor + ")");
    }
}
