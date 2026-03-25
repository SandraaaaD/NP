package z46;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class ComparatorProsechenRatingPaIme implements Comparator<Movie>{


    @Override
    public int compare(Movie o1, Movie o2) {
        if (Double.compare(o1.prosechen_rating(),o2.prosechen_rating())!=0){
            return Double.compare(o1.prosechen_rating(),o2.prosechen_rating());
        }
        else
            return o1.getTitle().compareTo(o2.getTitle());
    }
}

class ComparatorKoefPaIme implements Comparator<Movie>{
    double max;

    public ComparatorKoefPaIme(double max) {
        this.max = max;
    }

    @Override
    public int compare(Movie o1, Movie o2) {
        if (Double.compare(o1.koef()/max,o2.koef()/max)!=0){
            return Double.compare(o1.koef()/max,o2.koef()/max);
        }
        else
            return Integer.compare(o1.getRatings().size(),o2.getRatings().size());
    }
}




public class MoviesList {
    private List<Movie> lista;

    public MoviesList() {
        this.lista=new ArrayList<>();
    }

    public void addMovie(String title, List<Integer> ratings){
        lista.add(new Movie(title,ratings));
    }

    public List<Movie> top10ByAvgRating(){
        return lista.stream().sorted(new ComparatorProsechenRatingPaIme().reversed()).limit(10).collect(Collectors.toList());
    }

    public List<Movie> top10ByRatingCoef(){
        return lista.stream().sorted(new ComparatorKoefPaIme(maxBrRatings()).reversed()).limit(10).collect(Collectors.toList());

    }

    public double maxBrRatings(){
        return lista.stream().map(movie->movie.getRatings().size()).mapToDouble(br->br.doubleValue()).max().orElse(0.0);
    }
}
