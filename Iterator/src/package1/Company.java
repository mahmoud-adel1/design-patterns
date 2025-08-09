package package1;

import java.util.List;

public class Company implements Aggregate{

    private List<Employee> employees;

    public Company(List<Employee> employees) {
        this.employees = employees;
    }


    @Override
    public Iterator createIterator() {
        return new EmployeeIterator(employees);
    }
}
