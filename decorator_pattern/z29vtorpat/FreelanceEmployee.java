package z29vtorpat;


import java.util.List;

public class FreelanceEmployee extends EmployeeBase{
    private List<Integer> ticketPoints;

    public FreelanceEmployee(String id, String level, List<Integer> ticketPoints) {
        super(id, level);
        this.ticketPoints=ticketPoints;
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
    public void updateBonus(double amount) {
        totalBonus+=amount;
    }

    @Override
    public double getPlataZaOvertimeVoHourly() {
        return -1;
    }

    @Override
    public List<Integer> getTicketPoints() {
        return ticketPoints;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" Tickets count : %d Tickets points : %d", ticketPoints.size(), ticketPoints.stream().mapToInt(p->p.intValue()).sum());
    }
}
