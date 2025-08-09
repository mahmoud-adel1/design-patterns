package package1;

import package1.grades.Grade1Report;
import package1.grades.GradeReport;
import package1.reports.HTMLReport;

public class Main {
    public static void main(String[] args) {
        Grade1Report grade1Report = new Grade1Report(new HTMLReport());
        grade1Report.showReport();
    }
}