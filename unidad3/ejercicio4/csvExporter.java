public class csvExporter implements reportExporter {
    @Override
    public boolean validateAndExport(String[] data) {
        if (!validateData(data)) {
            return false;
        }
        return exportCsv(data);
    }

    private boolean validateData(String[] data) {
        if (data == null || data.length == 0) {
            System.out.println("CSV Exporter: No data to export.");
            return false;
        }
        for (String row : data) {
            if (row == null || row.trim().isEmpty()) {
                System.out.println("CSV Exporter: Invalid data format (empty field).");
                return false;
            }
        }
        System.out.println("CSV Exporter: Data validation passed.");
        return true;
    }

    private boolean exportCsv(String[] data) {
        System.out.println("CSV Exporter: Generating CSV report...");
        for (String row : data) {
            System.out.println("  Row: " + row);
        }
        System.out.println("CSV report generated successfully.");
        return true;
    }

    @Override
    public String getFormatName() {
        return "CSV";
    }
}
