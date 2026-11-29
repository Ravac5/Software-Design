public abstract class reportExporterFactory {
    public abstract reportExporter createExporter();

    public boolean exportReport(String[] data) {
        reportExporter exporter = createExporter();
        if (exporter == null) {
            System.out.println("Error: Could not create exporter.");
            return false;
        }

        if (!exporter.validateAndExport(data)) {
            System.out.println("Validation failed. Export aborted.");
            return false;
        }

        System.out.println("Report exported successfully in format: " + exporter.getFormatName());
        return true;
    }
}
