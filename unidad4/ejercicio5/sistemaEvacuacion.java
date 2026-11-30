public class sistemaEvacuacion implements observadorHumo {
    @Override
    public void alertar(String idSensor, String ubicacion, int nivelHumo) {
        System.out.println("Sistema de Evacuación: abriendo rutas de escape y señalización para "
                + ubicacion + " (sensor " + idSensor + ")");
    }
}
