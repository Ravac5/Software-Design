public class fabricaSoldadoRaso extends fabricaEnemigos {
    @Override
    public enemigo crearEnemigo() {
        System.out.println("Fabricando Soldado Raso...");
        return new soldadoRaso();
    }
}