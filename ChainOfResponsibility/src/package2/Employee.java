package package2;

import java.time.LocalDate;
import java.util.Date;

public class Employee {
    private int id;
    private String name;
    private LocalDate dateOfBirth;
    private LocalDate hireDate;
    private JobTitle jobTitle;
    private boolean isTerminated;

    public Employee() {
    }

    public Employee(int id, String name, LocalDate dateOfBirth, LocalDate hireDate, JobTitle jobTitle, boolean isTerminated) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.hireDate = hireDate;
        this.jobTitle = jobTitle;
        this.isTerminated = isTerminated;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public JobTitle getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(JobTitle jobTitle) {
        this.jobTitle = jobTitle;
    }

    public boolean isTerminated() {
        return isTerminated;
    }

    public void setTerminated(boolean terminated) {
        isTerminated = terminated;
    }
}
