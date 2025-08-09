package package1.grades;

import package1.reports.ReportBridge;

public class Grade3Report extends GradeReport{


    public Grade3Report(ReportBridge reportBridge) {
        super(reportBridge);
    }

    @Override
    public void showReport() {
        this.getReportBridge().showGrade3Report();
    }
}
