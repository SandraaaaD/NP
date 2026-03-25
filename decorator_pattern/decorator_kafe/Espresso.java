package decorator_kafe;

public class Espresso implements Beverage{
    boolean doubleShot;

    public Espresso(boolean doubleShot) {
        this.doubleShot = doubleShot;
    }

    @Override
    public double price() {
        return doubleShot ? 80 : 40;
    }

    @Override
    public String getDEscription() {
        return doubleShot ? "double espreso" : "single espreso";
    }
}
