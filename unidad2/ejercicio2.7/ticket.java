public final class ticket {
    private final int number;
    private final String terminalId;

    public ticket(int number, String terminalId) {
        if (number <= 0) {
            throw new IllegalArgumentException("ticket number must be greater than zero");
        }
        if (terminalId == null || terminalId.trim().isEmpty()) {
            throw new IllegalArgumentException("terminal id must not be empty");
        }
        this.number = number;
        this.terminalId = terminalId.trim();
    }

    public int getNumber() {
        return number;
    }

    public String getTerminalId() {
        return terminalId;
    }

    @Override
    public String toString() {
        return "ticket #" + number + " | terminal: " + terminalId;
    }
}
