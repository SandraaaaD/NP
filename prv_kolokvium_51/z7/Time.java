package z7;

public class Time implements Comparable<Time>{
    private int chas;
    private int minuti;

    public Time(int chas, int minuti) {
        this.chas = chas;
        this.minuti = minuti;
    }

    public static Time createTIme(String linija) throws UnsupportedFormatException,InvalidTimeException{
        String [] parts=linija.split("[:\\.]");
        if (parts.length==1){
            throw new UnsupportedFormatException(parts[0]);
        }
        else {
            int chas=Integer.parseInt(parts[0]);
            int minuti=Integer.parseInt(parts[1]);

            if (chas<0 || chas>23 || minuti<0 || minuti>60)
                throw new InvalidTimeException(linija);

            return new Time(chas,minuti);
        }
    }



    @Override
    public String toString() {
        return String.format("%d:%d",chas,minuti);
    }

    @Override
    public int compareTo(Time other) {
        if (Integer.compare(chas,other.chas)!=0){
           return Integer.compare(chas,other.chas);
        }
        else
            return Integer.compare(minuti,other.minuti);
    }



    public int getChas() {
        return chas;
    }

    public int getMinuti() {
        return minuti;
    }
}
