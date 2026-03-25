package lab_zad5;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;


public class Scheduler<T> {
    private List<Timestamp<T>> timestamps;

    public Scheduler() {
        timestamps = new ArrayList<>();
    }

    public void add(Timestamp<T> t){
        timestamps.add(t);
    }

    public boolean remove(Timestamp<T> t){
        return timestamps.remove(t);
    }

    public Timestamp<T> next(){
        LocalDateTime momentalno= LocalDateTime.now();
        long min_razlika=100000;
        Timestamp<T> tochen=null;
        for (Timestamp<T> t:timestamps){
            LocalDateTime vreme=t.getTime();
           if (vreme.isAfter(momentalno)){
               long razlika=vreme.until(momentalno, ChronoUnit.MINUTES);
               if (razlika<min_razlika){
                   min_razlika= Math.abs(razlika);
                   tochen=t;
               }
           }
        }

        return tochen;
    }

    public Timestamp<T> nextt(){
        LocalDateTime momentalno= LocalDateTime.now();
        Timestamp<T> tochen=null;
        for (Timestamp<T> t:timestamps){
            if(t.getTime().isAfter(momentalno)){
                if(tochen==null){
                    tochen=t;
                }

                if(t.getTime().isBefore(tochen.getTime())){
                    tochen=t;
                }
            }
        }

        return tochen;
    }

    public Timestamp<T> last(){
        LocalDateTime momentalno= LocalDateTime.now();
        long min_razlika=100000;
        Timestamp<T> tochen=null;
        for (Timestamp<T> t:timestamps){
            LocalDateTime vreme=t.getTime();
            if (vreme.isBefore(momentalno)){
                long razlika=vreme.until(momentalno, ChronoUnit.MINUTES);
                if (razlika<min_razlika){
                    min_razlika=Math.abs(razlika);
                    tochen=t;
                }
            }
        }

        return tochen;
    }

    public List<Timestamp<T>> getAll(LocalDateTime begin, LocalDateTime end){
          List<Timestamp<T>> nova=new ArrayList<>();

          for (Timestamp<T> t:timestamps){
              LocalDateTime vreme=t.getTime();
              if (vreme.isAfter(begin) && vreme.isBefore(end)){
                  nova.add(t);
              }
          }

          return nova;
    }

}
