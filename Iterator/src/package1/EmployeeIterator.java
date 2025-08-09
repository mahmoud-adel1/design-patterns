package package1;

import java.util.List;

public class EmployeeIterator implements Iterator{

    private List<Employee> employees;
    private int currentIndex = 0;

    public EmployeeIterator(List<Employee> employees) {
        this.employees = employees;
    }

    @Override
    public boolean hasNext() {
        if (currentIndex >= employees.size()) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public Employee next() {
        Employee employee = employees.get(currentIndex);
        currentIndex++;
        return employee;
    }
}
