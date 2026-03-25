package z29;

public class HourlyEmployee implements Employee{
    String id;
    public String level;
    double hours;

    public HourlyEmployee(String id, String level, double hours) {
        this.id = id;
        this.level = level;
        this.hours = hours;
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
    public double getPrekuvremeno(){
        double rate= PayrollSystem.hourlyRateByLevel.get(level);
        return (hours-40)*rate*1.5;
    }

    @Override
    public int getSumaTicketi() {
        return -1;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getLevel() {
        return level;
    }

    @Override
    public String toString() {
        return String.format("Employee ID: %s Level: %s Salary: %.2f Regular hours: %.2f Overtime hours: %.2f",id,level, getPlata(),hours>40?40:hours,hours>40?hours-40:0);
    }
}
