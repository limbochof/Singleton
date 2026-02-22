public class ReportDirector {
    public void constructReport(IReportBuilder builder) {
        builder.setHeader("Monthly Report");
        builder.setContent("Data analysis complete.");
        builder.setFooter("End of Document");
    }
}