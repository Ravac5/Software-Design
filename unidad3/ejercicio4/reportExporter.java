public interface reportExporter {
    boolean validateAndExport(String[] data);
    String getFormatName();
}
