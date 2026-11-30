public class pantallaExterior implements observador {
    @Override
    public void actualizar(double temperatura) {
        System.out.println("Panel Exterior: mostrando " + temperatura + " °C en el display LED");
    }
}
