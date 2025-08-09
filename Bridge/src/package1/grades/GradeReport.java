package package1.grades;

import package1.reports.ReportBridge;

public abstract class GradeReport {
    private ReportBridge reportBridge;

    public GradeReport(ReportBridge reportBridge) {
        this.reportBridge = reportBridge;
    }

    public ReportBridge getReportBridge() {
        return reportBridge;
    }

    public void setReportBridge(ReportBridge reportBridge) {
        this.reportBridge = reportBridge;
    }

    public abstract void showReport();

}
