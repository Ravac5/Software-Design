public class consolaAlerta implements canalAlerta {
    @Override
    public void enviar(String mensaje) {
        System.out.println("ENVIANDO ALERTA POR CONSOLA:");
        System.out.println(mensaje);
    }
}