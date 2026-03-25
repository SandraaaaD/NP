package z27;

public class GenericItem <T extends IHasTimestamp> implements Comparable<GenericItem>{
    private String category;
    private T element;


    public GenericItem(String category, T element) {
        this.category = category;
        this.element = element;
    }

    public String getCategory() {
        return category;
    }

    public T getElement() {
        return element;
    }

    @Override
    public int compareTo(GenericItem other) {
        return this.element.getTimestamp().getMonth().compareTo(other.getElement().getTimestamp().getMonth());
    }

    @Override
    public String toString() {
        return element.toString() ;
    }
}
