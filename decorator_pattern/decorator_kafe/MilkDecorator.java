package decorator_kafe;

public class MilkDecorator extends BeverageDecorator{

    public MilkDecorator(Beverage wrappedBbeverage) {
        super(wrappedBbeverage);
    }

    @Override
    public double price() {
        return wrappedBbeverage.price()+20;
    }

    @Override
    public String getDEscription() {
        String wrappedBeverageDesc = wrappedBbeverage.getDEscription();
        if (wrappedBeverageDesc.contains("with")){
            return wrappedBeverageDesc + ", milk";
        }
        else {
            return wrappedBeverageDesc + " with milk";
        }
    }
}
