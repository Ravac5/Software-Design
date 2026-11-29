import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public final class appointmentManager {
    private static final class Holder {
        private static final appointmentManager INSTANCE = new appointmentManager();
    }

    private final Set<appointmentSlot> agenda = new LinkedHashSet<>();
    private final Map<appointmentSlot, appointment> reservations = new LinkedHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    private appointmentManager() {
    }

    public static appointmentManager getInstance() {
        return Holder.INSTANCE;
    }

    public boolean loadSlot(String professional, LocalDate date, LocalTime time) {
        appointmentSlot slot = new appointmentSlot(professional, date, time);

        lock.lock();
        try {
            return agenda.add(slot);
        } finally {
            lock.unlock();
        }
    }

    public appointmentResult reserve(String patient, String professional, LocalDate date, LocalTime time) {
        if (patient == null || patient.trim().isEmpty()) {
            throw new IllegalArgumentException("patient must not be empty");
        }
        appointmentSlot slot = new appointmentSlot(professional, date, time);
        String normalizedPatient = patient.trim();

        lock.lock();
        try {
            if (!agenda.contains(slot)) {
                return appointmentResult.NOT_AVAILABLE;
            }
            if (reservations.containsKey(slot)) {
                return appointmentResult.OCCUPIED;
            }
            reservations.put(slot, new appointment(slot, normalizedPatient));
            return appointmentResult.RESERVED;
        } finally {
            lock.unlock();
        }
    }

    public appointment cancel(String professional, LocalDate date, LocalTime time) {
        appointmentSlot slot = new appointmentSlot(professional, date, time);

        lock.lock();
        try {
            return reservations.remove(slot);
        } finally {
            lock.unlock();
        }
    }

    public List<appointmentSlot> getAvailableSlots(String professional, LocalDate date) {
        validateProfessional(professional);
        validateDate(date);
        String normalizedProfessional = professional.trim();

        List<appointmentSlot> available = new ArrayList<>();
        lock.lock();
        try {
            for (appointmentSlot slot : agenda) {
                if (slot.getProfessional().equals(normalizedProfessional)
                        && slot.getDate().equals(date)
                        && !reservations.containsKey(slot)) {
                    available.add(slot);
                }
            }
        } finally {
            lock.unlock();
        }
        return Collections.unmodifiableList(available);
    }

    public List<agendaEntry> getAgenda(String professional, LocalDate date) {
        validateProfessional(professional);
        validateDate(date);
        String normalizedProfessional = professional.trim();

        List<agendaEntry> entries = new ArrayList<>();
        lock.lock();
        try {
            for (appointmentSlot slot : agenda) {
                if (slot.getProfessional().equals(normalizedProfessional) && slot.getDate().equals(date)) {
                    appointment reservation = reservations.get(slot);
                    entries.add(new agendaEntry(slot, reservation == null ? null : reservation.getPatient()));
                }
            }
        } finally {
            lock.unlock();
        }
        return Collections.unmodifiableList(entries);
    }

    public appointment getReservation(String professional, LocalDate date, LocalTime time) {
        appointmentSlot slot = new appointmentSlot(professional, date, time);

        lock.lock();
        try {
            return reservations.get(slot);
        } finally {
            lock.unlock();
        }
    }

    public boolean isReserved(String professional, LocalDate date, LocalTime time) {
        return getReservation(professional, date, time) != null;
    }

    private static void validateProfessional(String professional) {
        if (professional == null || professional.trim().isEmpty()) {
            throw new IllegalArgumentException("professional must not be empty");
        }
    }

    private static void validateDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
    }
}
