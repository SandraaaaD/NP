package z24;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class ComparatorTitlePaPrice implements Comparator<Book> {
    @Override
    public int compare(Book o1, Book o2) {
        if (o1.getTitle().compareTo(o2.getTitle())!=0)
            return o1.getTitle().compareTo(o2.getTitle());
        else
            return Float.compare(o1.getPrice(),o2.getPrice());
    }
}

class ComparatorPrice implements Comparator<Book>{

    @Override
    public int compare(Book o1, Book o2) {
        if (Float.compare(o1.getPrice(),o2.getPrice())!=0)
            return Float.compare(o1.getPrice(),o2.getPrice());
        else
            return o1.getTitle().compareTo(o2.getTitle());
    }
}

public class BookCollection {
    private List<Book> lista;

    public BookCollection() {
        this.lista = new ArrayList<>();
    }

    public void addBook(Book book){
        lista.add(book);
    }

    public void printByCategory(String category){
        lista
                .stream()
                .filter(b->b.getCategory().equals(category))
                .sorted(new ComparatorTitlePaPrice())
                .forEach(System.out::println);
    }


    public List<Book> getCheapestN(int n) {
        return lista.stream().sorted(new ComparatorPrice()).limit(n).collect(Collectors.toList());
    }
}
