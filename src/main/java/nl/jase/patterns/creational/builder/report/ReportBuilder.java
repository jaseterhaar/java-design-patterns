package nl.jase.patterns.creational.builder.report;

public interface ReportBuilder {

    void buildHeader(String title);

    void buildBody(String content);

    void buildFooter(String footer);
}