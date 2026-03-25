package z28;

public class HourlyEmployee extends Employee{
    private double hours;


    public HourlyEmployee(String id, String level,double hours) {
        super(id, level);
        this.hours=hours;
    }

    public double getHours() {
        return hours;
    }


    @Override
    public String toString() {
//        return "ID: "+getId()+" Hourly Employee";
        double regular_h;
        double overtime_h;
        if (hours<=40){
            regular_h=hours;
            overtime_h=0;
        }
        else{
            regular_h=40;
            overtime_h=hours-40;
        }
        return String.format("Employee ID: %s Level: %s Salary: %.2f Regular hours: %.2f Overtime hours: %.2f",getId(),getLevel(),plata(),regular_h,overtime_h);
    }

    @Override
    double plata() {
        double vk=0;
        double rate=PayrollSystem.hourlyRateByLevel.get(getLevel());
        if (hours<=40){
//            vk+=(hours*rate);
            return hours*rate;
        }

        else
        {
//            vk+=(40*rate);
//            vk+=((hours-40)*rate*1.5);
            return (40*rate)+((hours-40)*rate*1.5);
        }
//        return vk;
    }
}
