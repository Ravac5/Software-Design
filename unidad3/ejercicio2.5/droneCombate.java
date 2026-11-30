public class droneCombate implements enemigo {
    private final int salud;
    private final int daño;
    private final int velocidad;

    public droneCombate() {
        this.salud = 30;
        this.daño = 15;
        this.velocidad = 6;
    }

    @Override
    public int getSalud() {
        return salud;
    }

    @Override
    public int getDaño() {
        return daño;
    }

    @Override
    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public String getTipo() {
        return "Drone de Combate";
    }
}