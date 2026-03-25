package decorator_kafe;

public class CoffeShopTesy {

    static void main() {
        Beverage coffe=new Espresso(true);
        Beverage withMilk=new MilkDecorator(coffe);
        Beverage finalb=new CreamDecorator(withMilk);

        System.out.println(finalb.price());
        System.out.println(finalb.getDEscription());
    }
}
