package package1.grades;

import package1.reports.ReportBridge;

public class Grade2Report extends GradeReport{


    public Grade2Report(ReportBridge reportBridge) {
        super(reportBridge);
    }

    @Override
    public void showReport() {
        this.getReportBridge().showGrade2Report();
    }
}
