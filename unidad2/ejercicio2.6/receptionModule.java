import java.time.LocalTime;

public class receptionModule {
    private final hospitalConfig config;

    public receptionModule() {
        config = hospitalConfig.getInstance();
    }

    public hospitalConfig getConfig() {
        return config;
    }

    public void updateHospitalName(String hospitalName) {
        config.setHospitalName(hospitalName);
    }

    public void updateSchedule(LocalTime openingTime, LocalTime closingTime) {
        config.setSchedule(openingTime, closingTime);
    }

    public void updateAppointmentDuration(int minutes) {
        config.setAppointmentDurationMinutes(minutes);
    }

    public void showConfig() {
        System.out.println("[RECEPTION] Hospital: " + config.getHospitalName());
        System.out.println("[RECEPTION] Opening time: " + config.getOpeningTime());
        System.out.println("[RECEPTION] Closing time: " + config.getClosingTime());
        System.out.println("[RECEPTION] Appointment duration: " + config.getAppointmentDurationMinutes() + " minutes");
    }
}
