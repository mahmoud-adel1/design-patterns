package package2;

public class TeamLeader extends ApprovalHandler{

    @Override
    public void process(VacationRequest vacationRequest) {
        if (vacationRequest.getEmployee().getJobTitle() == JobTitle.DEVELOPER &&
                vacationRequest.getTotalDays() <= 3) {
            System.out.println("Request has been approved by Team Leader");
        } else {
            callNext(vacationRequest);
        }
    }
}
