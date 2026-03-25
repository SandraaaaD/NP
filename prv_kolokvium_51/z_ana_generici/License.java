package z_ana_generici;

public class License implements Quantifiable, Comparable<License>{
    private String title;
    private String region;
    private String category;
    private int units;
    private double ratePerPoint;

    public License(String title, String region, String category, int units, double ratePerPoint) throws IllegalArgumentException{
        if (title==null || category==null || region==null || units<0 || ratePerPoint<0)
            throw new IllegalArgumentException("greshka vo const");
        this.title = title;
        this.region = region;
        this.category = category;
        this.units = units;
        this.ratePerPoint = ratePerPoint;
    }

    @Override
    public double amount() {
        return units*ratePerPoint;
    }

    @Override
    public int compareTo(License other) {
        if (Double.compare(other.amount(),this.amount())!=0)
            return Double.compare(other.amount(),this.amount());
        else if (this.category.compareTo(other.category)!=0)
            return this.category.compareTo(other.category);
        else
            return this.title.compareTo(other.title);
    }

    @Override
    public String toString() {
        return String.format("%s [%s|%s] units=%d rp=%.2f total=%.2f",title,category,region,units,ratePerPoint,amount());
    }
}
