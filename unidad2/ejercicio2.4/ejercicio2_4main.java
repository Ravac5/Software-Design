import java.time.LocalDate;
import java.util.List;

public class ejercicio2_4main {
    public static void main(String[] args) {
        loanCounter counter1 = new loanCounter();
        loanCounter counter2 = new loanCounter();

        System.out.println("Same manager in both counters: " + (counter1.getManager() == counter2.getManager()));
        System.out.println("Same manager as getInstance(): " + (counter1.getManager() == loanManager.getInstance()));

        LocalDate date = LocalDate.of(2026, 11, 29);

        System.out.println();
        System.out.println("================ COUNTER 1: REGISTER LOAN ================");
        loan first = counter1.registerLoan("CIEN-001", "SOC-101", date);
        System.out.println("Loan registered: " + first);

        System.out.println();
        System.out.println("================ COUNTER 2: SAME COPY REJECTED ================");
        try {
            counter2.registerLoan("CIEN-001", "SOC-202", date);
        } catch (IllegalStateException e) {
            System.out.println("Loan rejected: " + e.getMessage());
        }
        System.out.println("Copy CIEN-001 still on loan: " + counter1.getManager().isOnLoan("CIEN-001"));

        System.out.println();
        System.out.println("================ COUNTER 2: DIFFERENT COPY, SAME TITLE ================");
        loan second = counter2.registerLoan("CIEN-002", "SOC-202", date);
        System.out.println("Loan registered: " + second);
        System.out.println("CIEN-001 and CIEN-002 are different physical copies of the same title.");

        System.out.println();
        System.out.println("================ ACTIVE LOANS BY MEMBER ================");
        showLoans("SOC-101", counter1.getActiveLoans("SOC-101"));
        showLoans("SOC-202", counter2.getActiveLoans("SOC-202"));

        System.out.println();
        System.out.println("================ COUNTER 2: RETURN COPY ================");
        loan returned = counter2.registerReturn("CIEN-001");
        System.out.println("Return registered: " + returned);
        System.out.println("Copy CIEN-001 on loan now: " + counter1.getManager().isOnLoan("CIEN-001"));

        System.out.println();
        System.out.println("================ COUNTER 1: LOAN ENABLED AGAIN ================");
        loan third = counter1.registerLoan("CIEN-001", "SOC-303", date);
        System.out.println("Loan registered: " + third);

        System.out.println();
        System.out.println("================ INVALID RETURN ================");
        try {
            counter1.registerReturn("RAYUELA-999");
        } catch (IllegalStateException e) {
            System.out.println("Return rejected: " + e.getMessage());
        }
        System.out.println("Total active loans after rejected return: " + counter1.getManager().getTotalActiveLoans());

        System.out.println();
        System.out.println("================ VALIDATION TESTS ================");
        try {
            counter1.registerLoan("", "SOC-404", date);
        } catch (IllegalArgumentException e) {
            System.out.println("Empty copy id rejected: " + e.getMessage());
        }
        try {
            counter1.registerLoan("RAYUELA-001", " ", date);
        } catch (IllegalArgumentException e) {
            System.out.println("Empty member id rejected: " + e.getMessage());
        }
        try {
            counter1.registerLoan("RAYUELA-001", "SOC-404", null);
        } catch (IllegalArgumentException e) {
            System.out.println("Null date rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("================ FINAL ACTIVE LOANS ================");
        for (loan loan : counter1.getManager().getActiveLoans()) {
            System.out.println(loan);
        }
        System.out.println("Total active loans: " + counter1.getManager().getTotalActiveLoans());
        System.out.println("=====================================================");
    }

    private static void showLoans(String memberId, List<loan> loans) {
        System.out.println("Member " + memberId + ":");
        if (loans.isEmpty()) {
            System.out.println("  (no active loans)");
            return;
        }
        for (loan loan : loans) {
            System.out.println("  " + loan);
        }
    }
}
