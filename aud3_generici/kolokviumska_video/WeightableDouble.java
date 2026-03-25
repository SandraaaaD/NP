package kolokviumska_video;

public class WeightableDouble implements Weightable, Comparable<WeightableDouble> {
    private double weight;
    public WeightableDouble(double weight) {
        this.weight = weight;
    }



    @Override
    public double getWeight() {
        return weight;
    }



    @Override
    public int compareTo(WeightableDouble other) {
        return Double.compare(this.getWeight(),other.getWeight());
    }
}
