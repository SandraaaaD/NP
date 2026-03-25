package z25;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

class SporedvanjeAveragePopustPaIme implements Comparator<Store> {

    @Override
    public int compare(Store o1, Store o2) {
        if (Double.compare(o1.averageDiscount(),o2.averageDiscount())!=0){
            return Double.compare(o1.averageDiscount(),o2.averageDiscount());
        }
        else
            return o1.ime.compareTo(o2.ime);
    }
}


class SporedvanjeTotalPopustPaIme implements Comparator<Store> {

    @Override
    public int compare(Store o1, Store o2) {
        if (Double.compare(o1.totalDiscount(),o2.totalDiscount())!=0){
            return Double.compare(o1.totalDiscount(),o2.totalDiscount());
        }
        else
            return o1.ime.compareTo(o2.ime);
    }
}

public class Discounts {
    List<Store> stores;

    public Discounts() {
        this.stores=new ArrayList<>();
    }

    public int readStores(InputStream in){
        BufferedReader reader=new BufferedReader(new InputStreamReader(in));
        stores=reader.lines().filter(Objects::nonNull).map(linija->Store.createStore(linija)).collect(Collectors.toList());

//        stores.stream().forEach(store-> System.out.println(store));

        return stores.size();
    }


    public List<Store> byAverageDiscount(){
        return stores.stream().sorted(new SporedvanjeAveragePopustPaIme().reversed()).limit(3).collect(Collectors.toList());
    }

    public List<Store> byTotalDiscount(){
        return stores.stream().sorted(new SporedvanjeTotalPopustPaIme()).limit(3).collect(Collectors.toList());
    }


}
