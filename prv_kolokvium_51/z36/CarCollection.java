package z36;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class ComparatorCenaPaMoknost implements Comparator<Car> {
    @Override
    public int compare(Car o1, Car o2) {
        if (Integer.compare(o1.getPrice(),o2.getPrice())!=0){
            return Integer.compare(o1.getPrice(),o2.getPrice());
        }
        else
            return Float.compare(o1.getPower(),o2.getPower());
    }
}

class ComparatorModel implements Comparator<Car> {
    @Override
    public int compare(Car o1, Car o2) {
        return o1.getModel().compareTo(o2.getModel());
    }
}

public class CarCollection {
    private List<Car> lista;

    public CarCollection() {
        this.lista=new ArrayList<>();
    }

    public void addCar(Car car){
        lista.add(car);
    }

    public List<Car> getList(){
        return lista;
    }

    public void sortByPrice(boolean ascending){
        if (ascending){
            lista=lista.stream().sorted(new ComparatorCenaPaMoknost()).collect(Collectors.toList());
        }
        else
            lista=lista.stream().sorted(new ComparatorCenaPaMoknost().reversed()).collect(Collectors.toList());

    }

    public List<Car> filterByManufacturer(String manufacturer){
        return lista.stream().filter(c->c.getManufacturer().toLowerCase().equals(manufacturer.toLowerCase())).sorted(new ComparatorModel()).collect(Collectors.toList());
    }
}
