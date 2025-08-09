package package2;

public class RequestDaysValidation extends ApprovalHandler{

    @Override
    public void process(VacationRequest vacationRequest) {
        if (vacationRequest.getTotalDays() < 1) {
            System.out.println("Request has been rejected because of invalid days");
        } else {
            callNext(vacationRequest);
        }
    }
}
