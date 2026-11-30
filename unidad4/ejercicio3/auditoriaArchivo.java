import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class auditoriaArchivo implements observadorAuditoria {
    private final String rutaArchivo;

    public auditoriaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void auditar(String mensaje) {
        try (PrintWriter salida = new PrintWriter(new FileWriter(rutaArchivo, true))) {
            salida.println("[AUDITORÍA ARCHIVO] " + mensaje);
            System.out.println("[AUDITORÍA ARCHIVO] evento escrito en " + rutaArchivo);
        } catch (IOException e) {
            System.out.println("Error al escribir la auditoría: " + e.getMessage());
        }
    }
}
