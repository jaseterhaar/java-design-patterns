package nl.jase.patterns.creational.builder.report;

public class Main {

    static void main() {
        ReportDirector director = new ReportDirector();

        HtmlReportBuilder htmlBuilder = new HtmlReportBuilder();
        director.construct(htmlBuilder);
        HtmlReport htmlReport = htmlBuilder.getResult();

        MarkdownReportBuilder markdownBuilder = new MarkdownReportBuilder();
        director.construct(markdownBuilder);
        MarkdownReport markdownReport = markdownBuilder.getResult();

        System.out.println("HTML Report:");
        System.out.println(htmlReport.content());

        System.out.println();

        System.out.println("Markdown Report:");
        System.out.println(markdownReport.content());
    }
}