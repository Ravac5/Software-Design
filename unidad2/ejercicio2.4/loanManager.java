import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class loanManager {
    private static volatile loanManager instance;

    private final Map<String, loan> activeLoans = new LinkedHashMap<>();
    private final Object lock = new Object();

    private loanManager() {
    }

    public static loanManager getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (loanManager.class) {
            if (instance == null) {
                instance = new loanManager();
            }
            return instance;
        }
    }

    public loan registerLoan(String copyId, String memberId, LocalDate date) {
        validate(copyId, "copy id");
        validate(memberId, "member id");
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }

        String normalizedCopyId = copyId.trim();
        synchronized (lock) {
            if (activeLoans.containsKey(normalizedCopyId)) {
                throw new IllegalStateException("copy already on loan: " + normalizedCopyId);
            }
            loan newLoan = new loan(normalizedCopyId, memberId.trim(), date);
            activeLoans.put(normalizedCopyId, newLoan);
            return newLoan;
        }
    }

    public loan registerReturn(String copyId) {
        validate(copyId, "copy id");
        String normalizedCopyId = copyId.trim();

        synchronized (lock) {
            if (!activeLoans.containsKey(normalizedCopyId)) {
                throw new IllegalStateException("copy has no active loan: " + normalizedCopyId);
            }
            return activeLoans.remove(normalizedCopyId);
        }
    }

    public List<loan> getActiveLoansByMember(String memberId) {
        validate(memberId, "member id");
        String normalizedMemberId = memberId.trim();

        List<loan> result = new ArrayList<>();
        synchronized (lock) {
            for (loan loan : activeLoans.values()) {
                if (loan.getMemberId().equals(normalizedMemberId)) {
                    result.add(loan);
                }
            }
        }
        return Collections.unmodifiableList(result);
    }

    public boolean isOnLoan(String copyId) {
        validate(copyId, "copy id");
        synchronized (lock) {
            return activeLoans.containsKey(copyId.trim());
        }
    }

    public List<loan> getActiveLoans() {
        synchronized (lock) {
            return Collections.unmodifiableList(new ArrayList<>(activeLoans.values()));
        }
    }

    public int getTotalActiveLoans() {
        synchronized (lock) {
            return activeLoans.size();
        }
    }

    private static void validate(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must not be empty");
        }
    }
}
