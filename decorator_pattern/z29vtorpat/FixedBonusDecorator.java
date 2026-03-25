package z29vtorpat;

import java.util.List;

public class FixedBonusDecorator extends EmpDecorator{
    double bonus;
    public FixedBonusDecorator(Employee wrappedEmployee,double bonus) {
        super(wrappedEmployee);
        this.bonus=bonus;
        wrappedEmployee.updateBonus(getBonus());
    }

    @Override
    public double getPlata() {
        return wrappedEmployee.getPlata();
    }

    @Override
    public double getBonus() {
        return bonus;
    }

    @Override
    public void updateBonus(double amount) {
        wrappedEmployee.updateBonus(amount);
    }

    @Override
    public double getPlataZaOvertimeVoHourly() {
        return wrappedEmployee.getPlataZaOvertimeVoHourly();
    }

    @Override
    public List<Integer> getTicketPoints() {
        return wrappedEmployee.getTicketPoints();
    }
}
