package package2;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Ali");
        employee.setDateOfBirth(LocalDate.of(1995,1,1));
        employee.setHireDate(LocalDate.of(2022,1,1));
        employee.setJobTitle(JobTitle.CTO);

        VacationRequest vacationRequest = new VacationRequest(employee,
                LocalDate.now().plusDays(5),
                LocalDate.now().plusDays(3));

        RequestDaysValidation requestDaysValidation = new RequestDaysValidation();
        TeamLeader teamLeader = new TeamLeader();
        TechnicalManager technicalManager = new TechnicalManager();
        CTO cto = new CTO();
        CEO ceo = new CEO();

        requestDaysValidation.setNextHandler(teamLeader);
        teamLeader.setNextHandler(technicalManager);
        technicalManager.setNextHandler(cto);
        cto.setNextHandler(ceo);

        requestDaysValidation.process(vacationRequest);
    }
}
