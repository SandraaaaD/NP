import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Searcher extends Thread{
    int start;
    int end;
    int max;

    public Searcher(int start, int end) {
        this.start = start;
        this.end = end;
        max=naogjamax.ARRAY[start];
    }

    public int getMax() {
        return max;
    }

    @Override
    public void run() {
        for (int i=start;i<end;i++){
            if (naogjamax.ARRAY[i]>max){
                max=naogjamax.ARRAY[i];
            }
        }
    }


}

public class naogjamax {
    static int SIZE=1000000;
    static int SEARCHER=1000;
    static Random RANDOM=new Random();
    static  int ARRAY[]=new int[SIZE];
    static void main() {
        for (int i=0;i<SIZE;i++){
            ARRAY[i]=RANDOM.nextInt(1000000);
        }

        List<Searcher> searchers=new ArrayList<>();

        int step=SIZE/SEARCHER;
        for (int start=0;start<SIZE;start+=step){
            int end=start+step;
            searchers.add(new Searcher(start,end));
        }

        searchers.forEach(Searcher::start);
        for (Searcher searcher : searchers) {
            try {
                searcher.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println(searchers.stream().mapToInt(Searcher::getMax).max().orElse(0));
    }
}
