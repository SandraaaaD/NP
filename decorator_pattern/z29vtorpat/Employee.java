package z29vtorpat;

import java.util.List;

public interface Employee {
    double getPlata();
    double getBonus();

    void updateBonus ( double amount ) ;

    double getPlataZaOvertimeVoHourly();


    String getLevel();
    List<Integer> getTicketPoints();
}
