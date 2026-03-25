package z_healthy_meals_ana_vlezna;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HealthyMeals {
    private List<String> healthy_meals;
    private List<Person> lista_persons;

    public HealthyMeals() {
        this.lista_persons = new ArrayList<>();
        this.healthy_meals=new ArrayList<>();
    }

    public void evaluate(InputStream is, OutputStream os) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(is));
        String linija;
        linija=reader.readLine();
        String[] p=linija.split("\\s+");
//        for (int i=0;i<p.length;i++){
//            healthy_meals.add(p[i]);
//        }
        healthy_meals=Arrays.asList(p);
//        System.out.println(healthy_meals);

        while ((linija=reader.readLine())!=null && !linija.isEmpty()){
            String []parts=linija.split("\\s+");
            String id=parts[0];
            List<String> meals=new ArrayList<>();
            for (int i=1;i<parts.length;i++){
                meals.add(parts[i]);
            }

            lista_persons.add(new Person(id,meals));
        }

//        System.out.println(lista_persons);

        //printanje
        lista_persons.stream().forEach(person->person.setHealthy_meals(healthy_meals));

        lista_persons.stream().sorted().forEach(person-> System.out.println(person));
    }
}
