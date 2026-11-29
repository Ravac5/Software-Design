public class ejercicio4main {
    public static void main(String[] args) {
        System.out.println("=== Exporting report in PDF format ===");
        reportExporterFactory pdfFactory = new pdfExporterFactory();
        String[] financialData = {
                "Monthly Report - October 2026",
                "Revenue: $52,340.00",
                "Expenses: $38,120.00",
                "Net Profit: $14,220.00"
        };
        pdfFactory.exportReport(financialData);

        System.out.println();

        System.out.println("=== Exporting report in CSV format ===");
        reportExporterFactory csvFactory = new csvExporterFactory();
        csvFactory.exportReport(financialData);
    }
}
