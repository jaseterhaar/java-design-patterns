package nl.jase.patterns.creational.builder.report;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MarkdownReportBuilderTest {

    @Test
    void shouldBuildMarkdownReport() {
        MarkdownReportBuilder builder = new MarkdownReportBuilder();

        builder.buildHeader("Title");
        builder.buildBody("Content");
        builder.buildFooter("Footer");

        MarkdownReport report = builder.getResult();

        String expected = """
            # Title
            Content
            *Footer*
            """;

        assertEquals(expected, report.content());
    }
}