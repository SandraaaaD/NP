package zad2;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;

public class Anagrams {

    public Anagrams() {

    }

    public static void findAll(InputStream inputStream) throws IOException {
        Map<String, TreeSet<String>> mapa=new LinkedHashMap<>();

        BufferedReader reader=new BufferedReader(new InputStreamReader(inputStream));
        String linija;
        while ((linija=reader.readLine())!=null){
            char[] chars = linija.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);


            mapa.computeIfAbsent(sorted,k->new TreeSet<>()).add(linija);

        }

//        for (Set value:mapa.values()){
//            value.stream().forEach(zbor-> System.out.print(zbor+" "));
//            System.out.println();
//        }
        for (String key:mapa.keySet()){
            System.out.print(key+"    ");
            mapa.get(key).stream().forEach(zbor-> System.out.print(zbor+" "));
            System.out.println();
        }


    }

    public static void main(String[] args) throws IOException {
        findAll(System.in);
    }

}
