import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Counter extends Thread{
    public static int COUNTER=0;
    static Semaphore semaphore=new Semaphore(1);

    public Counter(){

    }


    @Override
    public void run() {
        try {
            semaphore.acquire(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for (int i=1;i<=10000;i++)
            COUNTER++;
        semaphore.release();
    }
}



public class spodelen_brojach {
    static void main() {
        List<Counter> counters=new ArrayList<>();



        for (int i=1;i<=1000;i++){
            counters.add(new Counter());
        }

        counters.forEach(Counter::start);
        for (Counter counter : counters) {
            try {
                counter.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println(Counter.COUNTER);

    }
}
