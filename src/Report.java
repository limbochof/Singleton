public class Report {
    public String header, content, footer;

    @Override
    public String toString() {
        return "Report Output:\n" + header + "\n" + content + "\n" + footer;
    }
}