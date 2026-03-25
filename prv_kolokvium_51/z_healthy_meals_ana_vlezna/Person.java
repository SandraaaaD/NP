package z_healthy_meals_ana_vlezna;

import java.util.ArrayList;
import java.util.List;

public class Person implements Comparable<Person>{
    private String id;
    private List<String> meals;
    private List<String> healthy_meals;

    public Person(String id, List<String> meals) {
        this.id = id;
        this.meals = meals;
        this.healthy_meals=new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<String> getMeals() {
        return meals;
    }

    @Override
    public String toString() {
        return String.format("Person ID: %s %d",id,brojach_healthy());
    }

    public List<String> getHealthy_meals() {
        return healthy_meals;
    }

    public void setHealthy_meals(List<String> healthy_meals) {
        this.healthy_meals = healthy_meals;
    }

    public long brojach_healthy(){ //count so long
        return meals.stream().filter(meal->healthy_meals.contains(meal)).distinct().count();
    }


    @Override
    public int compareTo(Person other) {
        if (Long.compare(other.brojach_healthy(),this.brojach_healthy())!=0)
            return Long.compare(other.brojach_healthy(),this.brojach_healthy());
        else
            return this.id.compareTo(other.id);
    }
}
