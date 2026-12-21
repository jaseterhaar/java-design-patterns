package nl.jase.patterns.creational.builder.report;

public class HtmlReportBuilder implements ReportBuilder {

    private final StringBuilder content = new StringBuilder();

    @Override
    public void buildHeader(String title) {
        this.content.append("<h1>").append(title).append("</h1>").append("\n");
    }

    @Override
    public void buildBody(String content) {
        this.content.append("<p>").append(content).append("</p>").append("\n");
    }

    @Override
    public void buildFooter(String footer) {
        content.append("<footer>").append(footer).append("</footer>").append("\n");
    }

    public HtmlReport getResult() {
        return new HtmlReport(content.toString());
    }
}