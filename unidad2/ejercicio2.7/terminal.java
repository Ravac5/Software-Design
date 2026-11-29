public class terminal {
    private final String terminalId;
    private final ticketGenerator generator;

    public terminal(String terminalId) {
        if (terminalId == null || terminalId.trim().isEmpty()) {
            throw new IllegalArgumentException("terminal id must not be empty");
        }
        this.terminalId = terminalId.trim();
        this.generator = ticketGenerator.getInstance();
    }

    public String getTerminalId() {
        return terminalId;
    }

    public ticketGenerator getGenerator() {
        return generator;
    }

    public ticket requestNumber() {
        return generator.requestNumber(terminalId);
    }
}
