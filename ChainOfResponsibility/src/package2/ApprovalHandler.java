package package2;

public abstract class ApprovalHandler {
    private ApprovalHandler nextHandler;

    public void setNextHandler(ApprovalHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void process(VacationRequest vacationRequest);

    public void callNext(VacationRequest vacationRequest) {
        if (nextHandler != null) {
            nextHandler.process(vacationRequest);
        }
    }
}
