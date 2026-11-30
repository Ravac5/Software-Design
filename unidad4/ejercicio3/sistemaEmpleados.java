import java.util.LinkedHashMap;
import java.util.Map;

public class sistemaEmpleados extends sujetoAuditoria {
    private final Map<String, String> empleados = new LinkedHashMap<>();

    public void altaEmpleado(String nombre, String puesto) {
        empleados.put(nombre, puesto);
        notificarEvento("ALTA: empleado '" + nombre + "' registrado con puesto '" + puesto + "'");
    }

    public void bajaEmpleado(String nombre) {
        if (empleados.remove(nombre) != null) {
            notificarEvento("BAJA: empleado '" + nombre + "' eliminado del sistema");
        } else {
            notificarEvento("BAJA: no se encontró al empleado '" + nombre + "'");
        }
    }

    public void modificarEmpleado(String nombre, String nuevoPuesto) {
        if (empleados.containsKey(nombre)) {
            empleados.put(nombre, nuevoPuesto);
            notificarEvento("MODIFICACIÓN: empleado '" + nombre + "' actualizado a puesto '" + nuevoPuesto + "'");
        } else {
            notificarEvento("MODIFICACIÓN: no se encontró al empleado '" + nombre + "'");
        }
    }
}
