package decorator_kafe;

abstract public class BeverageDecorator implements Beverage{
    Beverage wrappedBbeverage;

    public BeverageDecorator(Beverage wrappedBbeverage) {
        this.wrappedBbeverage = wrappedBbeverage;
    }
}
