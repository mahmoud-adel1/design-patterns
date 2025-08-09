package package1.grades;

import package1.reports.ReportBridge;

public class Grade1Report extends GradeReport{


    public Grade1Report(ReportBridge reportBridge) {
        super(reportBridge);
    }

    @Override
    public void showReport() {
        this.getReportBridge().showGrade1Report();
    }
}
