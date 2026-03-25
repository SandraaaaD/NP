package z10;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Triple <T extends Number & Comparable<T>>{
    private List<T> list;

    public Triple(T a, T b, T c) {
        list=new ArrayList<T>();
        list.add(a);
        list.add(b);
        list.add(c);
    }


    public Double max() {
        return list.stream()
                .mapToDouble(br->br.doubleValue())
                .max()
                .orElse(0.0);
    }

    public Double avarage() {
        return list.stream()
                .mapToDouble(br->br.doubleValue())
                .average()
                .orElse(0.0);
    }

    public void sort() {
        list=list.stream().sorted().collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return String.format("%.2f %.2f %.2f",list.get(0).doubleValue(),list.get(1).doubleValue(),list.get(2).doubleValue());
    }
}
