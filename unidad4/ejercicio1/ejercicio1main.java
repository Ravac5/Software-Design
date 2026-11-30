public class ejercicio1main {
    public static void main(String[] args) {
        System.out.println("=== Notificador de Cambio de Temperatura ===\n");

        estacionMeteorologica estacion = new estacionMeteorologica();

        pantallaSalon salon = new pantallaSalon();
        pantallaOficina oficina = new pantallaOficina();
        pantallaExterior exterior = new pantallaExterior();

        // Se registran las pantallas interesadas en recibir las actualizaciones
        estacion.registrarObservador(salon);
        estacion.registrarObservador(oficina);
        estacion.registrarObservador(exterior);

        // Al cambiar la temperatura se notifica a todos los observadores
        estacion.setTemperatura(21.5);

        // Se desvincula una pantalla y se vuelve a actualizar la temperatura
        System.out.println("\n--- Se desvincula la pantalla de la oficina ---");
        estacion.eliminarObservador(oficina);

        estacion.setTemperatura(27.8);

        System.out.println("\n=== Fin de la demostración ===");
    }
}
