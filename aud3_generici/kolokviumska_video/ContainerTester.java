package kolokviumska_video;

import java.util.List;
import java.util.Scanner;

public class ContainerTester {
    public static void main(String[] args) {
        Container<WeightableDouble> container1 = new Container<>();
        Container<WeightableDouble> container2 = new Container<>();
        Container<WeightableString> container3 = new Container<>();

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int p = sc.nextInt();

        double a = sc.nextDouble();
        double b = sc.nextDouble();

        WeightableDouble wa = new WeightableDouble(a);
        WeightableDouble wb = new WeightableDouble(b);

        for (int i = 0; i < n; i++) {
            double weight = sc.nextDouble();
            container1.addElement(new WeightableDouble(weight));
        }

        for (int i = 0; i < m; i++) {
            double weight = sc.nextDouble();
            container2.addElement(new WeightableDouble(weight));
        }

        for (int i = 0; i < p; i++) {
            String s = sc.next();
            container3.addElement(new WeightableString(s));
        }

        List<WeightableDouble> resultSmaller = container1.lighterThan(wa);
        List<WeightableDouble> resultBetween = container1.between(wa, wb);

        System.out.println("Lighter than " + wa.getWeight() + ": ");
        for (WeightableDouble w : resultSmaller) {
            System.out.println(w.getWeight());
        }
        System.out.println("Between " + wa.getWeight() + " and " + wb.getWeight() + ": ");
        for (WeightableDouble wd : resultBetween) {
            System.out.println(wd.getWeight());
        }


        System.out.println("Comparison");
        System.out.println(container1.compareTo(container2));
//        System.out.println(container1.compareTo(container3));
    }
}

