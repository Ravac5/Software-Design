public class ejercicio3main {
    public static void main(String[] args) {
        System.out.println("=== Registro Automático de Auditoría por Consola ===\n");

        sistemaEmpleados sistema = new sistemaEmpleados();

        observadorAuditoria consola = new auditoriaConsola();
        observadorAuditoria archivo = new auditoriaArchivo("auditoria.log");

        // Suscripción dinámica de los auditores
        sistema.suscribir(consola);
        sistema.suscribir(archivo);

        System.out.println("\n--- Operaciones de negocio ---");
        sistema.altaEmpleado("Ana Torres", "Analista");
        sistema.modificarEmpleado("Ana Torres", "Gerente");
        sistema.altaEmpleado("Luis Pérez", "Desarrollador");
        sistema.bajaEmpleado("Luis Pérez");

        System.out.println("\n--- Se desuscribe el auditor de consola ---");
        sistema.desuscribir(consola);
        sistema.altaEmpleado("Marta Ruiz", "Diseñadora");

        System.out.println("\n--- Se vuelve a suscribir el auditor de consola ---");
        sistema.suscribir(consola);
        sistema.modificarEmpleado("Marta Ruiz", "Líder de diseño");

        System.out.println("\n=== Fin de la demostración ===");
    }
}
