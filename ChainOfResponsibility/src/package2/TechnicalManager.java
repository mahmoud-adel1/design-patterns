package package2;

public class TechnicalManager extends ApprovalHandler{

    @Override
    public void process(VacationRequest vacationRequest) {
        if (vacationRequest.getEmployee().getJobTitle() == JobTitle.TEAM_LEADER ||
            (vacationRequest.getEmployee().getJobTitle() == JobTitle.DEVELOPER &&
                    vacationRequest.getTotalDays() > 3)  ) {
            System.out.println("Request has been approved by Technical Manager");
        } else {
            callNext(vacationRequest);
        }
    }
}
