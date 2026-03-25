package z29vtorpat;

import java.util.List;

public class HourlyEmployee extends EmployeeBase{
    double hours;

    public HourlyEmployee(String id, String level, double hours) {
        super(id, level);
        this.hours=hours;
    }

    @Override
    public double getPlata() {
        double rate= PayrollSystem.hourlyRateByLevel.get(level);
        if (hours<=40){
            return hours*rate;
        }

        else
        {
            return (40*rate)+((hours-40)*rate*1.5);
        }
    }

    @Override
    public double getBonus() {
        return 0;
    }

    @Override
    public void updateBonus(double amount) {
        totalBonus+=amount;
    }

    @Override
    public double getPlataZaOvertimeVoHourly() {
        double rate= PayrollSystem.hourlyRateByLevel.get(level);
        if (hours>40)
            return (hours-40)*rate*1.5;
        else
            return 0;
    }

    @Override
    public List<Integer> getTicketPoints() {
        return null;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" Regular hours : %.2f Overtime hours : %.2f", hours>40 ? 40:hours, hours>40 ? hours-40:0);
    }
}
