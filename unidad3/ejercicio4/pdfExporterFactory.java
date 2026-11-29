public class pdfExporterFactory extends reportExporterFactory {
    @Override
    public reportExporter createExporter() {
        System.out.println("PDF Exporter Factory: Creating PDF exporter instance.");
        return new pdfExporter();
    }
}
