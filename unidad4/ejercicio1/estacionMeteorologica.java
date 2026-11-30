public class estacionMeteorologica extends sujetoObservable {
    private double temperatura;

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
        System.out.println("\nEstación meteorológica: nueva temperatura = " + temperatura + " °C");
        notificarObservadores(temperatura);
    }
}
