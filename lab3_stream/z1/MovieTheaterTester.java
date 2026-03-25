package z1;

import java.io.IOException;


public class MovieTheaterTester {
    public static void main(String[] args) {
        MovieTheater mt = new MovieTheater();
        try {
            mt.readMovies2(System.in);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return;
        }
        System.out.println("SORTING BY RATING");
        mt.printByRatingAndTitle();
//        System.out.println("\nSORTING BY GENRE");
//        mt.printByGenreAndTitle();
//        System.out.println("\nSORTING BY YEAR");
//        mt.printByYearAndTitle();
    }
}