package zad3;

import java.util.*;
import java.util.stream.Collectors;

public class LibrarySystem {
    private String name;
    private List<Book> lista_knigi;
    private List<Member> lista_members;

    public LibrarySystem(String name) {
        this.name = name;
        this.lista_knigi=new ArrayList<>();
        this.lista_members=new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Book> getLista_knigi() {
        return lista_knigi;
    }

    public List<Member> getLista_members() {
        return lista_members;
    }

    public void registerMember(String id, String fullName){
        lista_members.add(new Member(id,fullName));
    }

    public void addBook(String isbn, String title, String author, int year){
        Book kniga=new Book(isbn,title,year,author);

        Book ista=lista_knigi.stream().filter(k->k.getIsbn().equals(isbn)).findFirst().orElse(null);
        if (ista!=null){ //ke smeni oti e referenca kon istio obj
            ista.setAvailable(ista.getAvailable()+1);
        }
        else {
            lista_knigi.add(kniga);
        }
    }


    public void borrowBook(String memberId, String isbn){
        Book kniga=lista_knigi.stream().filter(k->k.getIsbn().equals(isbn)).findFirst().orElse(null);
        Member member=lista_members.stream().filter(m->m.getId().equals(memberId)).findFirst().orElse(null);

        if (kniga!=null && member!=null){
            if (kniga.getAvailable()==0){
                kniga.getMembers_na_chekanje().add(memberId);
            }
            else {
                member.setTotal_borrows(member.getTotal_borrows()+1);
                member.setBorrowed_now(member.getBorrowed_now()+1);

                kniga.setAvailable(kniga.getAvailable()-1);
                kniga.setBorrowed(kniga.getBorrowed()+1);
                kniga.getCurrentBorrowrs().add(memberId);
            }
        }
    }


    public void returnBook(String memberId, String isbn){
        Book kniga=lista_knigi.stream().filter(k->k.getIsbn().equals(isbn)).findFirst().orElse(null);
        Member member=lista_members.stream().filter(m->m.getId().equals(memberId)).findFirst().orElse(null);
        if (kniga!=null && member!=null){
            kniga.setAvailable(kniga.getAvailable()+1);
            kniga.getCurrentBorrowrs().remove(memberId);

            member.setBorrowed_now(member.getBorrowed_now()-1);


            if (!kniga.getMembers_na_chekanje().isEmpty()){
                borrowBook(kniga.getMembers_na_chekanje().get(0),isbn);
                kniga.getMembers_na_chekanje().remove(0);
            }
        }
    }

    public void printMembers(){
        lista_members.stream().sorted().forEach(member-> System.out.println(member));
    }

    public void printBooks(){
        lista_knigi.stream().sorted().forEach(kniga-> System.out.println(kniga));
    }

    public void printBookCurrentBorrowers(String isbn){
        Book kniga=lista_knigi.stream().filter(k->k.getIsbn().equals(isbn)).findFirst().orElse(null);
        if (kniga!=null){
            String rez=kniga.getCurrentBorrowrs().stream().sorted().collect(Collectors.joining(", "));
            System.out.println(rez);
        }
    }

    public void printTopAuthors(){
        Map<String,Integer> mapa=lista_knigi.stream().collect(Collectors.groupingBy(
                kniga->kniga.getAvtor(),
                TreeMap::new,
                Collectors.summingInt(book->book.getBorrowed())
        ));

        mapa.entrySet().stream()
                .sorted(
                        Comparator.<Map.Entry<String, Integer>>comparingInt(Map.Entry::getValue).reversed()
                                .thenComparing(Map.Entry::getKey)
                )


                .forEach(e ->
                        System.out.println(e.getKey() + " - " + e.getValue())
                );
    }

    //bez optional
     public Map<String, Book> getTopBookPerAuthor(){
         return lista_knigi.stream().collect(Collectors.groupingBy(
                 kniga->kniga.getAvtor(),
                 TreeMap::new,
//                 Collectors.maxBy(Comparator.comparing(kniga->kniga.getBorrowed()))

                 Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(kniga->kniga.getBorrowed())),opt->opt.get())
         ));
     }

     //so optional
    public Map<String, Optional<Book>> getTopBookPerAuthor2(){
        return lista_knigi.stream().collect(Collectors.groupingBy(
                kniga->kniga.getAvtor(),
                TreeMap::new,
                 Collectors.maxBy(Comparator.comparing(kniga->kniga.getBorrowed()))

        ));
    }


     public Map<String, Integer> getBooksWaitingListSize(){
         Map<String, Integer> mapa= lista_knigi.stream().collect(Collectors.groupingBy(
                 kniga->kniga.getIsbn(),
                 LinkedHashMap::new,
                 Collectors.summingInt(book->book.getMembers_na_chekanje().size())
         ));

         return mapa.entrySet().stream().sorted(Comparator.<Map.Entry<String, Integer>>comparingInt(Map.Entry::getValue).reversed()
                 .thenComparing(Map.Entry::getKey))
                 .collect(Collectors.toMap(k -> k.getKey(), v -> v.getValue(), (a,b) -> a, LinkedHashMap::new));
     }
}
