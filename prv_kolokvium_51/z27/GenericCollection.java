package z27;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
@SuppressWarnings("Warnings")
public class GenericCollection <T extends IHasTimestamp & Comparable>{
    List<GenericItem<T>> lista;

    public GenericCollection() {
        this.lista=new ArrayList<>();
    }

    void addGenericItem (String category, T element){
        lista.add(new GenericItem<>(category,element));
    }

    public List<GenericItem<T>> findAllBetween (LocalDateTime from, LocalDateTime to){
        return lista.stream().filter(item->item.getElement().getTimestamp().isAfter(from) && item.getElement().getTimestamp().isBefore(to)).collect(Collectors.toList());
    }


    public List<GenericItem<T>> itemsFromCategories (List<String> categories){
        return lista.stream().filter(item->categories.contains(item.getCategory())).collect(Collectors.toList());
    }

    public Map<String, Set<GenericItem<T>>> byMonthAndDay(){
        return lista.stream().collect(Collectors.groupingBy(
                item->String.format("%d-%d",item.getElement().getTimestamp().getMonthValue(),item.getElement().getTimestamp().getDayOfMonth()),
                TreeMap::new,
                Collectors.toCollection(TreeSet::new)
        ));
    }

    public Map<Integer, Long> countByYear(){
        return lista.stream().collect(Collectors.groupingBy(
                item->item.getElement().getTimestamp().getYear(),
                TreeMap::new,
                Collectors.counting()

        ));
    }
}
