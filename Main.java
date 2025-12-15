package Practical_7;

public class Main {
    public static void main(String[] args) {
        Report report = new SimpleReport();

        report = new HeaderDecorator(report);
        report = new FooterDecorator(report);

        System.out.println(report.generate());
    }
}
