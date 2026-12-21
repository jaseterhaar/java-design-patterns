package nl.jase.patterns.creational.builder.report;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HtmlReportBuilderTest {

    @Test
    void shouldBuildHtmlReport() {
        HtmlReportBuilder builder = new HtmlReportBuilder();

        builder.buildHeader("Title");
        builder.buildBody("Content");
        builder.buildFooter("Footer");

        HtmlReport report = builder.getResult();

        String expected = """
            <h1>Title</h1>
            <p>Content</p>
            <footer>Footer</footer>
            """;

        assertEquals(expected, report.content());
    }
}