package z44;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

class ComparatorDataPaIme implements Comparator<Event> {

    @Override
    public int compare(Event o1, Event o2) {
        if (o1.getVreme().compareTo(o2.getVreme())!=0)
            return o1.getVreme().compareTo(o2.getVreme());
        else
            return o1.getIme().compareTo(o2.getIme());
    }
}

public class EventCalendar {
    private List<Event> lista;
    private int godina;

    public EventCalendar(int godina) {
        this.godina = godina;
        this.lista=new ArrayList<>();
    }

    public List<Event> getLista() {
        return lista;
    }

    public int getGodina() {
        return godina;
    }

    public void addEvent(String name, String location, LocalDateTime date) throws WrongDateException{
        if (date.getYear()!=godina)
            throw new WrongDateException(String.format("Wrong date: Thu Feb 14 11:00:00 UTC 2013"));

        lista.add(new Event(name,location,date));
    }

    public void listEvents(LocalDateTime date){
        lista.stream().filter(event->event.getVreme().toLocalDate().equals(date.toLocalDate())).sorted(new ComparatorDataPaIme()).forEach(event-> System.out.println(event));
        if (lista.stream().filter(event->event.getVreme().toLocalDate().equals(date.toLocalDate())).count()==0)
            System.out.println("No events on this day!");
    }

    public void listByMonth(){
        Map<Integer,Long> mapa_po_meseci=lista.stream().collect(Collectors.groupingBy(
                event -> event.getVreme().getMonthValue(),
                TreeMap::new,
                Collectors.counting()
        ));

        for (int i=1;i<13;i++){
            if (mapa_po_meseci.get(i)==null)
                mapa_po_meseci.putIfAbsent(i,Long.parseLong("0"));
        }

        for (int m:mapa_po_meseci.keySet()){
            System.out.println(m+" : "+mapa_po_meseci.get(m));
        }
    }




}
