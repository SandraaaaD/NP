package z29;

abstract public class EmployeeDecorator implements Employee{
    protected Employee wrapped_employee;

    public EmployeeDecorator(Employee wrapped_employee) {
        this.wrapped_employee = wrapped_employee;
    }
}
