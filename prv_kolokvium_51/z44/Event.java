package z44;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Event implements Comparable<Event>{
    private String ime;
    private String lokacija;
    private LocalDateTime vreme;

    public Event(String ime, String lokacija, LocalDateTime vreme) {
        this.ime = ime;
        this.lokacija = lokacija;
        this.vreme = vreme;
    }

    public String getIme() {
        return ime;
    }

    public String getLokacija() {
        return lokacija;
    }

    public LocalDateTime getVreme() {
        return vreme;
    }

    @Override
    public String toString() {
        return String.format("%d %s, %d %d:%d at %s, %s",vreme.getDayOfMonth(),vreme.format(DateTimeFormatter.ofPattern("MMM")),vreme.getYear(),vreme.getHour(),vreme.getMinute(),lokacija,ime);
    }


    @Override
    public int compareTo(Event other) {
        return this.getVreme().toLocalTime().compareTo(other.getVreme().toLocalTime());
    }
}
