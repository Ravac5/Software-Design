import java.time.LocalDate;
import java.util.List;

public class loanCounter {
    private final loanManager manager;

    public loanCounter() {
        manager = loanManager.getInstance();
    }

    public loanManager getManager() {
        return manager;
    }

    public loan registerLoan(String copyId, String memberId, LocalDate date) {
        return manager.registerLoan(copyId, memberId, date);
    }

    public loan registerReturn(String copyId) {
        return manager.registerReturn(copyId);
    }

    public List<loan> getActiveLoans(String memberId) {
        return manager.getActiveLoansByMember(memberId);
    }
}
