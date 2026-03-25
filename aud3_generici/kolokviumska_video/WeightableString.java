package kolokviumska_video;

public class WeightableString implements Weightable, Comparable<WeightableString>{
    String word;
    public WeightableString(String word) {
        this.word = word;
    }


    @Override
    public double getWeight() {
        return word.length();
    }

    @Override
    public int compareTo(WeightableString other) {
        return Integer.compare(this.word.length(), other.word.length());
    }
}