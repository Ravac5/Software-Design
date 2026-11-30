public class soldadoRaso implements enemigo {
    private final int salud;
    private final int daño;
    private final int velocidad;

    public soldadoRaso() {
        this.salud = 50;
        this.daño = 10;
        this.velocidad = 3;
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
        return "Soldado Raso";
    }
}