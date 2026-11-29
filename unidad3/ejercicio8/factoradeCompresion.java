public abstract class factoradeCompresion {
    public abstract compresor crearCompresor();

    public void procesarCompresion(String archivo) {
        compresor c = crearCompresor();
        if (c == null) {
            System.out.println("Error: No se pudo crear el compresor.");
            return;
        }
        System.out.println("Iniciando compresión con formato: " + c.getFormato());
        c.comprimir(archivo);
        System.out.println("Compresión finalizada.\n");
    }
}
