package z48;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class StudentRecords {
    private List<StudentR> lista_studentR;

    public StudentRecords() {
        this.lista_studentR=new ArrayList<>();
    }

    public List<StudentR> getLista_studentR() {
        return lista_studentR;
    }

    public int readRecords(InputStream inputStream){
        BufferedReader reader=new BufferedReader(new InputStreamReader(inputStream));
        lista_studentR=reader.lines().filter(Objects::nonNull).map(linija->StudentR.createStudentR(linija)).collect(Collectors.toList());

//        for (StudentR studentR:lista_studentR){
//            System.out.println(studentR);
//        }

        return lista_studentR.size();

    }

    public void writeTable(OutputStream outputStream){
        PrintWriter printWriter=new PrintWriter(outputStream);

        Map<String,Long> mapa=new TreeMap<>();
        mapa=lista_studentR.stream().sorted().collect(Collectors.groupingBy(
                studentR -> studentR.getNasoka(),
//                () -> new TreeMap<String, List<StudentR>>(Comparator.reverseOrder()),
                TreeMap::new,
                Collectors.counting()
        ));

        for (String smer: mapa.keySet()){
            System.out.println(smer+":");
            System.out.println(mapa.get(smer));
        }

        printWriter.flush();
    }


//    public void writeDistribution(OutputStream outputStream){
//        Map<String,Long> mapa_smer_so_10ki=new TreeMap<>();
//        mapa_smer_so_10ki=lista_studentR.stream().sorted(Comparator.comparing(StudentR::brojach_10ki)).collect(Collectors.groupingBy(
//                studentR -> studentR.getNasoka(),
//                LinkedHashMap::new,
//                Collectors.summingLong(student->student.brojach_10ki())
//        ));
//
//        for (String smer: mapa_smer_so_10ki.keySet()){
//            System.out.println(smer+":");
//            System.out.println(mapa_smer_so_10ki.get(smer));
//        }
//
//
//    }




}
