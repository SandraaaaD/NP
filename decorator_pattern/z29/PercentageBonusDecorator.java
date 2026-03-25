package z29;

public class PercentageBonusDecorator extends EmployeeDecorator {
    double bonus;

    public PercentageBonusDecorator(Employee wrapped_employee,double bonus) {
        super(wrapped_employee);
        this.bonus=bonus;
    }

    @Override
    public double getPlata() {
        return wrapped_employee.getPlata()+getBonus();
    }

    @Override
    public double getBonus() {
        return wrapped_employee.getPlata()*bonus/100;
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
        return wrapped_employee + " Bonus: "+getBonus()+"\n";
    }
}
