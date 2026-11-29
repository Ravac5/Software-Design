public interface conectorIoT {
    boolean inicializar(String host, int puerto, String credenciales);
    boolean conectar();
    boolean desconectar();
    String getEstado();
    String getMetricas();
}