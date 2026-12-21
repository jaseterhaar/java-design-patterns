package nl.jase.patterns.creational.builder.report;

import java.util.ArrayList;
import java.util.List;

class RecordingReportBuilder implements ReportBuilder {

    private final List<String> steps = new ArrayList<>();

    @Override
    public void buildHeader(String title) {
        steps.add("HEADER: " + title);
    }

    @Override
    public void buildBody(String content) {
        steps.add("BODY: " + content);
    }

    @Override
    public void buildFooter(String footer) {
        steps.add("FOOTER: " + footer);
    }

    public List<String> getSteps() {
        return List.copyOf(steps);
    }
}