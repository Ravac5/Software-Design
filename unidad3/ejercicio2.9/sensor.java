public interface sensor {
    boolean inicializar(String parametros);
    String leerDatos();
    String getEstado();
    String getMetricas();
}