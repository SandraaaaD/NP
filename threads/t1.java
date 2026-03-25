import java.util.ArrayList;
import java.util.List;

class Printer extends Thread{
    int numberTOPrint;

    public Printer(int n){
        this.numberTOPrint=n;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(numberTOPrint*10);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(numberTOPrint);
    }
}

public class t1 {
    static void main() {
        List<Thread> threads=new ArrayList<>();

        int n=100;
        for (int i=1;i<n;i++){
            threads.add(new Printer(i));
        }

        threads.forEach(Thread::start);

        for (Thread thread:threads){
            try {
                thread.join(); //mora za da gi pocheka site da zavrshat
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
