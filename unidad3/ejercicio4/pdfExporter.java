public class pdfExporter implements reportExporter {
    @Override
    public boolean validateAndExport(String[] data) {
        if (!validateData(data)) {
            return false;
        }
        return exportPdf(data);
    }

    private boolean validateData(String[] data) {
        if (data == null || data.length == 0) {
            System.out.println("PDF Exporter: No data to export.");
            return false;
        }
        for (String row : data) {
            if (row == null || row.trim().isEmpty()) {
                System.out.println("PDF Exporter: Invalid data format.");
                return false;
            }
        }
        System.out.println("PDF Exporter: Data validation passed.");
        return true;
    }

    private boolean exportPdf(String[] data) {
        System.out.println("PDF Exporter: Generating PDF report...");
        for (String row : data) {
            System.out.println("  Row: " + row);
        }
        System.out.println("PDF report generated successfully.");
        return true;
    }

    @Override
    public String getFormatName() {
        return "PDF";
    }
}
