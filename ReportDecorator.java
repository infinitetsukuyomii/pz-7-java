package Practical_7;

public abstract class ReportDecorator implements Report {
    protected Report wrappedReport;

    public ReportDecorator(Report wrappedReport) {
        this.wrappedReport = wrappedReport;
    }

    @Override
    public String generate() {
        return wrappedReport.generate();
    }
}
