package z29vtorpat;

import java.util.List;

public class PercentageBonusDecorator extends EmpDecorator{
    double bonus;

    public PercentageBonusDecorator(Employee wrappedEmployee,double bonus) {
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
        return wrappedEmployee.getPlata()*bonus/100;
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
