package decorator_kafe;

public class BrewCoffe implements Beverage{
    @Override
    public double price() {
        return 50;
    }

    @Override
    public String getDEscription() {
        return "Brew";
    }
}
