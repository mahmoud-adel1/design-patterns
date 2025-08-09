package package2;

public class CTO extends ApprovalHandler{

    @Override
    public void process(VacationRequest vacationRequest) {
        if (vacationRequest.getEmployee().getJobTitle() == JobTitle.TECHNICAL_MANAGER) {
            System.out.println("request has been approved by CTO");
        } else {
            callNext(vacationRequest);
        }
    }

}
