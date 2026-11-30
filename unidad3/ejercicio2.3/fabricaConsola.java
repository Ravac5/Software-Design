public class fabricaConsola extends fabricaAlerta {
    @Override
    public canalAlerta crearAlerta() {
        System.out.println("Factory: Creando alertador por consola...");
        return new consolaAlerta();
    }
}