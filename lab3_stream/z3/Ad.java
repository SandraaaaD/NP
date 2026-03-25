package z3;

public class Ad implements Comparable<Ad>{
    private String id;
    private String category;
    private double bidValue;
    private double ctr;
    private String content;
    private int pomoshna;

    public Ad(String id, String category, double bidValue, double ctr, String content) {
        this.id = id;
        this.category = category;
        this.bidValue = bidValue;
        this.ctr = ctr;
        this.content = content;
    }

    public static Ad createAd(String linija){
        String [] parts=linija.split("\\s+");
        String id=parts[0];
        String category=parts[1];
        double bidValue=Double.parseDouble(parts[2]);
        double ctr=Double.parseDouble(parts[3]);
        String content="";
        for (int i=4;i< parts.length;i++){
            content+=parts[i]+" ";
        }

        return new Ad(id,category,bidValue,ctr,content);

    }

    public String getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public double getBidValue() {
        return bidValue;
    }

    public double getCtr() {
        return ctr;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return String.format("%s %s (bid=%.2f, ctr=%.2f%%) %s",id,category,bidValue,ctr*100,content);
    }

    @Override
    public int compareTo(Ad other) {
        if(Double.compare(this.bidValue,other.bidValue)!=0){
            return Double.compare(other.bidValue,this.bidValue);
        }
        else
            return this.id.compareTo(other.id);
    }

    public int getPomoshna() {
        return pomoshna;
    }

    public void setPomoshna(int pomoshna) {
        this.pomoshna = pomoshna;
    }

    public double totalScore(){
        return pomoshna+5.0*bidValue+100.0*ctr;
    }



}
