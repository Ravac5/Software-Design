public final class agendaEntry {
    private final appointmentSlot slot;
    private final String patient;

    public agendaEntry(appointmentSlot slot, String patient) {
        if (slot == null) {
            throw new IllegalArgumentException("slot must not be null");
        }
        this.slot = slot;
        this.patient = patient;
    }

    public appointmentSlot getSlot() {
        return slot;
    }

    public String getPatient() {
        return patient;
    }

    public boolean isAvailable() {
        return patient == null;
    }

    @Override
    public String toString() {
        if (isAvailable()) {
            return slot + " | AVAILABLE";
        }
        return slot + " | RESERVED by " + patient;
    }
}
