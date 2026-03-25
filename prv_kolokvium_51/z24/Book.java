package z24;

public class Book implements Comparable<Book>{
    private String title;
    private String category;
    private float price;

    public Book(String title, String category, float price) {
        this.title = title;
        this.category = category;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public float getPrice() {
        return price;
    }

    @Override
    public int compareTo(Book other) {
        if (getTitle().compareTo(other.getTitle())!=0)
            return getTitle().compareTo(other.getTitle());
        else
            return Float.compare(getPrice(),other.getPrice());
    }



    @Override
    public String toString() {
        return String.format("%s (%s) %.2f",title,category,price);
    }
}
