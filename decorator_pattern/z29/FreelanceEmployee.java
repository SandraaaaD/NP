package z29;

import java.util.List;

public class FreelanceEmployee implements Employee{
    String id;
    public String level;
    private List<Integer> ticketPoints;

    public FreelanceEmployee(String id, String level, List<Integer> ticketPoints) {
        this.id = id;
        this.level = level;
        this.ticketPoints = ticketPoints;
    }

    @Override
    public double getPlata() {
        double rate= PayrollSystem.ticketRateByLevel.get(level);
        return ticketPoints.stream().mapToDouble(ticket->ticket.doubleValue()).sum()*rate;
    }

    @Override
    public double getBonus() {
        return 0;
    }

    @Override
    public double getPrekuvremeno() {
        return 0;
    }

    @Override
    public int getSumaTicketi() {
        return (int)ticketPoints.stream().mapToInt(t->t.intValue()).count();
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
        return String.format("Employee ID: %s Level: %s Salary: %.2f ",id,level,getPlata());
    }
}
