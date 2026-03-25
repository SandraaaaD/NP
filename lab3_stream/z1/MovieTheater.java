package z1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class ComparatorZhanrPaNaslov implements Comparator<Movie> {

    @Override
    public int compare(Movie o1, Movie o2) {
        if (o1.getGenre().compareTo(o2.getGenre())!=0){
            return o1.getGenre().compareTo(o2.getGenre());
        }
        else
            return o1.getTitle().compareTo(o2.getTitle());
    }
}

class ComparatorGodinaPaNaslov implements Comparator<Movie> {

    @Override
    public int compare(Movie o1, Movie o2) {
        if (Integer.compare(o1.getYear(),o2.getYear())!=0){
            return Integer.compare(o1.getYear(),o2.getYear());
        }
        else
            return o1.getTitle().compareTo(o2.getTitle());
    }
}

class ComparatorRatingPaPaNaslov implements Comparator<Movie> {

    @Override
    public int compare(Movie o1, Movie o2) {
        if (Double.compare(o1.getAvgRating(),o2.getAvgRating())!=0){
            return Double.compare(o1.getAvgRating(),o2.getAvgRating());
        }
        else
            return o1.getTitle().compareTo(o2.getTitle());
    }
}







public class MovieTheater {
    private List<Movie> lista_movies;

    public MovieTheater() {
        this.lista_movies=new ArrayList<>();
    }

    public List<Movie> getLista_movies() {
        return lista_movies;
    }

    public void readMovies(InputStream in) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(in));

        int broj=Integer.parseInt(reader.readLine());
        for (int i=0;i<broj;i+=1){
            String title= reader.readLine();
            String genre=reader.readLine();
            int godina=Integer.parseInt(reader.readLine());
            String ratings=reader.readLine();
            String [] parts=ratings.split("\\s+");
            List<Double> lista_ratings=new ArrayList<>();
            for (int j=0;j<parts.length;j++)
            {
                lista_ratings.add(Double.parseDouble(parts[j]));
            }

            double avgRating=lista_ratings.stream().mapToDouble(r->r.doubleValue()).average().orElse(0);

            lista_movies.add(new Movie(title,genre,godina,avgRating));
        }

        lista_movies.stream().forEach(movie-> System.out.println(movie));
    }

    public void readMovies2(InputStream in) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(in));

        String linija;
        while (true)
        {
            linija=reader.readLine();
            if (linija!=null){
                String title= linija;
                String genre=reader.readLine();
                int godina=Integer.parseInt(reader.readLine());
                String ratings=reader.readLine();
                String [] parts=ratings.split("\\s+");
                List<Double> lista_ratings=new ArrayList<>();
                for (int j=0;j<parts.length;j++)
                {
                    lista_ratings.add(Double.parseDouble(parts[j]));
                }

                double avgRating=lista_ratings.stream().mapToDouble(r->r.doubleValue()).average().orElse(0);

                lista_movies.add(new Movie(title,genre,godina,avgRating));
            }
            else
                break;

        }

        lista_movies.stream().forEach(movie-> System.out.println(movie));
    }

    public void printByGenreAndTitle(){
        lista_movies.stream().sorted(new ComparatorZhanrPaNaslov()).forEach(movie-> System.out.println(movie));
    }

    public void printByYearAndTitle(){
        lista_movies.stream().sorted(new ComparatorGodinaPaNaslov()).forEach(movie-> System.out.println(movie));
    }

    public void printByRatingAndTitle(){
        lista_movies.stream().sorted(new ComparatorRatingPaPaNaslov()).forEach(movie-> System.out.println(movie));
    }

}





















//probaj dali ke ti tekneshe
//probaj bez n
//razgledaj ubo kako rabotat inputstream