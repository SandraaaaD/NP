package z_healthy_meals_ana_vlezna;

import java.io.IOException;

public class MealsTest {
    public static void main(String[] args) {
        HealthyMeals healthyMeals = new HealthyMeals();
        try {
            healthyMeals.evaluate(System.in, System.out);
        } catch (IOException e) {
            System.out.println("error");
        }
    }
}
