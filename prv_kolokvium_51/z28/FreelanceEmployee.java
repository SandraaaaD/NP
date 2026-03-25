package z28;

import java.util.List;

public class FreelanceEmployee extends Employee{
    private List<Integer> ticketPoints;

    public FreelanceEmployee(String id, String level,List<Integer> ticketPoints) {
        super(id, level);
        this.ticketPoints=ticketPoints;
    }

    public List<Integer> getTicketPoints() {
        return ticketPoints;
    }

    @Override
    public String toString() {
//        return "ID: "+getId()+" Freelance Employee";
        return String.format("Employee ID: %s Level: %s Salary: %.2f Tickets count: %d Tickets points: %.0f",getId(),getLevel(),plata(),(int)ticketPoints.size(),ticketPoints.stream().mapToDouble(t->t.doubleValue()).sum());
    }

    @Override
    double plata() {
        double rate=PayrollSystem.ticketRateByLevel.get(getLevel());
        return ticketPoints.stream().mapToDouble(ticket->ticket.doubleValue()).sum()*rate;
    }



}
