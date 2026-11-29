public class consultationModule {
    private final hospitalConfig config;

    public consultationModule() {
        config = hospitalConfig.getInstance();
    }

    public hospitalConfig getConfig() {
        return config;
    }

    public void showConfig() {
        System.out.println("[CONSULTATION] Hospital: " + config.getHospitalName());
        System.out.println("[CONSULTATION] Opening time: " + config.getOpeningTime());
        System.out.println("[CONSULTATION] Closing time: " + config.getClosingTime());
        System.out.println("[CONSULTATION] Appointment duration: " + config.getAppointmentDurationMinutes() + " minutes");
    }
}
