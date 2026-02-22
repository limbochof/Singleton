public class TextReportBuilder implements IReportBuilder {
    private Report report = new Report();

    public void setHeader(String h) { report.header = "TXT Header: " + h; }
    public void setContent(String c) { report.content = "TXT Content: " + c; }
    public void setFooter(String f) { report.footer = "TXT Footer: " + f; }
    public Report getReport() { return report; }
}