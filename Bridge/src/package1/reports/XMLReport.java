package package1.reports;

public class XMLReport implements ReportBridge{

    @Override
    public void showGrade1Report() {
        System.out.println("This is grade 1 report by XML");
    }

    @Override
    public void showGrade2Report() {
        System.out.println("This is grade 2 report by XML");
    }

    @Override
    public void showGrade3Report() {
        System.out.println("This is grade 3 report by XML");
    }
}
