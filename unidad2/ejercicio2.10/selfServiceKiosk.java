import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class selfServiceKiosk {
    private final appointmentManager manager;

    public selfServiceKiosk() {
        manager = appointmentManager.getInstance();
    }

    public appointmentManager getManager() {
        return manager;
    }

    public appointmentResult reserve(String patient, String professional, LocalDate date, LocalTime time) {
        return manager.reserve(patient, professional, date, time);
    }

    public appointment cancel(String professional, LocalDate date, LocalTime time) {
        return manager.cancel(professional, date, time);
    }

    public List<agendaEntry> getAgenda(String professional, LocalDate date) {
        return manager.getAgenda(professional, date);
    }

    public void showAgenda(String professional, LocalDate date) {
        System.out.println("[KIOSK] Agenda for " + professional + " on " + date);
        for (agendaEntry entry : getAgenda(professional, date)) {
            System.out.println("  " + entry);
        }
    }
}
