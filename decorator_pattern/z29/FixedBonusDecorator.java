package z29;

public class FixedBonusDecorator extends EmployeeDecorator {
    double bonus;
    public FixedBonusDecorator(Employee wrapped_employee, double bonus) {
        super(wrapped_employee);
        this.bonus=bonus;
    }


    @Override
    public double getPlata() {
        return wrapped_employee.getPlata();
    }

    @Override
    public double getBonus() {
        return bonus;
    }

    @Override
    public double getPrekuvremeno() {
        return wrapped_employee.getPrekuvremeno();
    }

    @Override
    public int getSumaTicketi() {
        return wrapped_employee.getSumaTicketi();
    }

    @Override
    public String getId() {
        return wrapped_employee.getId();
    }

    @Override
    public String getLevel() {
        return wrapped_employee.getLevel();
    }

    @Override
    public String toString() {
        return "FixedBonusDecorator{" +
                "bonus=" + bonus + "plata=" + getPlata() +
                ", wrapped_employee=" + wrapped_employee +
                '}';
    }
}
