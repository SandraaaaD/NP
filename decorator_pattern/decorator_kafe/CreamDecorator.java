package decorator_kafe;

public class CreamDecorator extends BeverageDecorator{
    public CreamDecorator(Beverage wrappedBbeverage) {
        super(wrappedBbeverage);
    }

    @Override
    public double price() {
        return wrappedBbeverage.price()+15;
    }

    @Override
    public String getDEscription() {
        String wrappedBeverageDesc = wrappedBbeverage.getDEscription();
        if (wrappedBeverageDesc.contains("with")){
            return wrappedBeverageDesc + ", cream";
        }
        else {
            return wrappedBeverageDesc + " with cream";
        }
    }
}
