package lab3;

import java.util.ArrayList;
import java.util.List;

public class Book implements Comparable<Book>{
    private String isbn;
    private String naslov;
    private int godina_izd;
    private String avtor;
    private int available;
    private int borrowed;

    private List<String> members_na_chekanje;

    private List<String> currentBorrowrs;




    public Book(String isbn, String naslov, int godina_izd, String avtor) {
        this.isbn = isbn;
        this.naslov = naslov;
        this.godina_izd = godina_izd;
        this.avtor=avtor;

        this.available=1;
        this.borrowed=0;

        this.members_na_chekanje=new ArrayList<>();
        this.currentBorrowrs=new ArrayList<>();
    }

    public String getIsbn() {
        return isbn;
    }

    public String getNaslov() {
        return naslov;
    }

    public int getGodina_izd() {
        return godina_izd;
    }

    public String getAvtor() {
        return avtor;
    }

    public int getAvailable() {
        return available;
    }

    public int getBorrowed() {
        return borrowed;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public void setBorrowed(int borrowed) {
        this.borrowed = borrowed;
    }

    public List<String> getCurrentBorrowrs() {
        return currentBorrowrs;
    }

    public List<String> getMembers_na_chekanje() {
        return members_na_chekanje;
    }

    @Override
    public String toString() {
        return String.format("%s - \"%s\" by %s (%d), available: %d, total borrows: %d",isbn,naslov,avtor,godina_izd,available,borrowed);
    }


    @Override
    public int compareTo(Book other) {
        if(Integer.compare(other.borrowed,this.borrowed)!=0)
            return Integer.compare(other.borrowed,this.borrowed);
        else
            return Integer.compare(this.godina_izd,other.godina_izd);
    }


}
