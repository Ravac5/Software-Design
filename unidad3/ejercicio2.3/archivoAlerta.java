public class archivoAlerta implements canalAlerta {
    @Override
    public void enviar(String mensaje) {
        System.out.println("GUARDANDO ALERTA EN ARCHIVO:");
        System.out.println("Archivo de log actualizado con: " + mensaje);
    }
}