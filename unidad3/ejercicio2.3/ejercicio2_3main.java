public class ejercicio2_3main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Alertas por Canal de Texto ===\n");

        // Cliente: elige el canal de salida
        fabricaAlerta factoryConsola = new fabricaConsola();
        canalAlerta alertaConsola = factoryConsola.crearAlerta();
        alertaConsola.enviar("Advertencia: Sobrecarga de CPU detectada en servidor-01");

        System.out.println();

        fabricaAlerta factoryArchivo = new fabricaArchivo();
        canalAlerta alertaArchivo = factoryArchivo.crearAlerta();
        alertaArchivo.enviar("Alerta: Memoria disponible por debajo del 10%");
        System.out.println();
        System.out.println("Ambos canales recibieron la misma alerta mediante sus factorias correspondientes.");
        System.out.println("====================================================");
    }
}