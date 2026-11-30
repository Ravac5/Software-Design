public class pantallaOficina implements observador {
    @Override
    public void actualizar(double temperatura) {
        String estado = temperatura >= 25.0 ? "ALERTA: ambiente caluroso" : "Temperatura agradable";
        System.out.println("Pantalla Oficina: " + temperatura + " °C -> " + estado);
    }
}
