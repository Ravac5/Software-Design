public final class appointment {
    private final appointmentSlot slot;
    private final String patient;

    public appointment(appointmentSlot slot, String patient) {
        if (slot == null) {
            throw new IllegalArgumentException("slot must not be null");
        }
        if (patient == null || patient.trim().isEmpty()) {
            throw new IllegalArgumentException("patient must not be empty");
        }
        this.slot = slot;
        this.patient = patient.trim();
    }

    public appointmentSlot getSlot() {
        return slot;
    }

    public String getPatient() {
        return patient;
    }

    @Override
    public String toString() {
        return slot + " | patient: " + patient;
    }
}
