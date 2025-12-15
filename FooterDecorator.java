package Practical_7;

public class FooterDecorator extends ReportDecorator {
    public FooterDecorator(Report wrappedReport) {
        super(wrappedReport);
    }

    @Override
    public String generate() {
        return super.generate() + "\n---\nReport Footer";
    }
}
