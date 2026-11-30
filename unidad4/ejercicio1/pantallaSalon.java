public class pantallaSalon implements observador {
    @Override
    public void actualizar(double temperatura) {
        System.out.println("Pantalla Salón: actualizando vista principal a " + temperatura + " °C");
    }
}
