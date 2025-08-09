package package2;

public class CEO extends ApprovalHandler{

    @Override
    public void process(VacationRequest vacationRequest) {
        if (vacationRequest.getEmployee().getJobTitle() == JobTitle.CTO) {
            System.out.println("request has been approved by CEO");
        } else {
            callNext(vacationRequest);
        }
    }


}
