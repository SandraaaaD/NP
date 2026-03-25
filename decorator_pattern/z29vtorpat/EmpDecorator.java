package z29vtorpat;

public abstract class EmpDecorator implements Employee{
    Employee wrappedEmployee;

    public EmpDecorator(Employee wrappedEmployee) {
        this.wrappedEmployee = wrappedEmployee;
    }

    @Override
    public String toString() {
        return wrappedEmployee.toString() + String . format (" Bonus : %.2f", getBonus () ) ;
    }

    @Override
    public String getLevel() {
        return wrappedEmployee.getLevel();
    }
}
