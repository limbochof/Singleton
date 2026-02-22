public class Main {
    public static void main(String[] args) {
        ConfigurationManager.getInstance().setSetting("Theme", "Dark");

        ReportDirector director = new ReportDirector();
        HtmlReportBuilder builder = new HtmlReportBuilder();
        director.constructReport(builder);
        System.out.println(builder.getReport());

        Order original = new Order();
        original.addProduct(new Product("Phone", 500));
        original.setDelivery("Air");

        Order fastCopy = original.clone();
        fastCopy.printSummary();
    }
}