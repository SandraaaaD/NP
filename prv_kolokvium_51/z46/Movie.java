package z46;

import java.util.List;

public class Movie{
    private String title;
    private List<Integer> ratings;

    public Movie(String title, List<Integer> ratings) {
        this.title = title;
        this.ratings = ratings;
    }

    public String getTitle() {
        return title;
    }

    public List<Integer> getRatings() {
        return ratings;
    }

    public double prosechen_rating(){
        return ratings.stream().mapToDouble(rating->rating.doubleValue()).average().orElse(0.0);
    }

    public double koef(){
        return (prosechen_rating()*ratings.size());
    }

    @Override
    public String toString() {
        return String.format("%s (%.2f) of %d ratings",title,prosechen_rating(),this.ratings.size());
    }




}
