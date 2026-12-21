package nl.jase.patterns.creational.builder.report;

public class MarkdownReportBuilder implements ReportBuilder {

    private final StringBuilder content = new StringBuilder();

    @Override
    public void buildHeader(String title) {
        this.content.append("# ").append(title).append("\n");
    }

    @Override
    public void buildBody(String content) {
        this.content.append(content).append("\n");
    }

    @Override
    public void buildFooter(String footer) {
        this.content.append("*").append(footer).append("*").append("\n");
    }

    public MarkdownReport getResult() {
        return new MarkdownReport(content.toString());
    }
}