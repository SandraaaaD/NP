package z42;

import java.util.List;

public class EdenDen implements Comparable<EdenDen>{
    private String den;
    private List<Double> temperaturi;

    public EdenDen(String den, List<Double> temperaturi) {
        this.den = den;
        this.temperaturi = temperaturi;
    }


    public String getDen() {
        return den;
    }

    public List<Double> getTemperaturi() {
        return temperaturi;
    }

    public int count(){
        return temperaturi.size();
    }

    public double max(){
        return temperaturi.stream().mapToDouble(temp->temp.doubleValue()).max().orElse(0.0);
    }

    public double min(){
        return temperaturi.stream().mapToDouble(temp->temp.doubleValue()).min().orElse(0.0);
    }

    public double average(){
        return temperaturi.stream().mapToDouble(temp->temp.doubleValue()).average().orElse(0.0);
    }

    public void setTemperaturi(List<Double> temperaturi) {
        this.temperaturi = temperaturi;
    }

    @Override
    public String toString() {
        return den+" "+temperaturi;
    }


    @Override
    public int compareTo(EdenDen other) {
        return Integer.compare(Integer.parseInt(this.den),Integer.parseInt(other.den));
    }
}
