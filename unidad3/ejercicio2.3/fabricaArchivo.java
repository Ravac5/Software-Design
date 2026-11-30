public class fabricaArchivo extends fabricaAlerta {
    @Override
    public canalAlerta crearAlerta() {
        System.out.println("Factory: Creando alertador por archivo...");
        return new archivoAlerta();
    }
}