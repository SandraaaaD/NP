package zad3;

public class Member implements Comparable<Member>{
    private String id;
    private String ime;

    private int total_borrows;
    private int borrowed_now;

    public Member(String id, String ime) {
        this.id = id;
        this.ime = ime;
        this.total_borrows=0;
        this.borrowed_now=0;
    }

    public String getId() {
        return id;
    }

    public String getIme() {
        return ime;
    }

    public int getTotal_borrows() {
        return total_borrows;
    }

    public void setTotal_borrows(int total_borrows) {
        this.total_borrows = total_borrows;
    }

    public int getBorrowed_now() {
        return borrowed_now;
    }

    public void setBorrowed_now(int borrowed_now) {
        this.borrowed_now = borrowed_now;
    }


    @Override
    public String toString() {
        return String.format("%s (%s) - borrowed now: %d, total borrows: %d",ime,id,borrowed_now,total_borrows);
    }


    @Override
    public int compareTo(Member other) {
        if(Integer.compare(other.borrowed_now,this.borrowed_now)!=0)
            return Integer.compare(other.borrowed_now,this.borrowed_now);
        else
            return this.ime.compareTo(other.ime);
    }
}
