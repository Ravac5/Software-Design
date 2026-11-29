import java.time.LocalTime;

public class ejercicio2_6main {
    public static void main(String[] args) {
        System.out.println("Instances created before first request: " + hospitalConfig.getCreationCount());

        receptionModule reception = new receptionModule();
        System.out.println("Instances created after reception request: " + hospitalConfig.getCreationCount());

        consultationModule consultation = new consultationModule();
        System.out.println("Instances created after consultation request: " + hospitalConfig.getCreationCount());

        System.out.println("Same config in both modules: " + (reception.getConfig() == consultation.getConfig()));
        System.out.println("Same config as getInstance(): " + (reception.getConfig() == hospitalConfig.getInstance()));

        System.out.println();
        System.out.println("================ INITIAL CONFIGURATION ================");
        reception.showConfig();
        consultation.showConfig();

        reception.updateHospitalName("Hospital San Martin");
        reception.updateSchedule(LocalTime.of(7, 30), LocalTime.of(19, 0));
        reception.updateAppointmentDuration(20);

        System.out.println();
        System.out.println("================ UPDATED CONFIGURATION ================");
        reception.showConfig();
        consultation.showConfig();

        hospitalConfig config = hospitalConfig.getInstance();

        System.out.println();
        System.out.println("================ VALIDATION TESTS ================");
        try {
            config.setHospitalName("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty name rejected: " + e.getMessage());
        }
        try {
            config.setAppointmentDurationMinutes(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Zero duration rejected: " + e.getMessage());
        }
        try {
            config.setAppointmentDurationMinutes(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Negative duration rejected: " + e.getMessage());
        }
        try {
            config.setSchedule(LocalTime.of(18, 0), LocalTime.of(9, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid schedule rejected: " + e.getMessage());
        }
        try {
            config.setOpeningTime(LocalTime.of(20, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid opening time rejected: " + e.getMessage());
        }
        try {
            config.setClosingTime(LocalTime.of(6, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid closing time rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Configuration after rejected values:");
        reception.showConfig();

        System.out.println();
        System.out.println("================ LAZY INSTANCE CHECK ================");
        int before = hospitalConfig.getCreationCount();
        for (int i = 0; i < 1000; i++) {
            hospitalConfig.getInstance();
        }
        int after = hospitalConfig.getCreationCount();
        System.out.println("Creation count before 1000 getInstance() calls: " + before);
        System.out.println("Creation count after 1000 getInstance() calls: " + after);
        System.out.println("Only one instance was ever created: " + (after == 1));
        System.out.println("=====================================================");
    }
}
