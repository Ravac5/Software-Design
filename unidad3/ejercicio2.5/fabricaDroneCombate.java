public class fabricaDroneCombate extends fabricaEnemigos {
    @Override
    public enemigo crearEnemigo() {
        System.out.println("Fabricando Drone de Combate...");
        return new droneCombate();
    }
}