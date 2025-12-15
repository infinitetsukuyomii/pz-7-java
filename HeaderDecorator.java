package Practical_7;

public class HeaderDecorator extends ReportDecorator {
    public HeaderDecorator(Report wrappedReport) {
        super(wrappedReport);
    }

    @Override
    public String generate() {
        return "Report Header\n---\n" + super.generate();
    }
}
