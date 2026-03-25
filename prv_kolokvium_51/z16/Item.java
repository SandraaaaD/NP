package z16;

public class Item {
    double price;
    String type;

    public Item(double price, String type) {
        this.price = price;
        this.type = type;
    }


    public double povrat(){
        if(type.equals("A")) {
            return price * 0.18 * 0.15;
        } else if(type.equals("B")) {
            return price * 0.05 * 0.15;
        }
        return 0;
    }


}
