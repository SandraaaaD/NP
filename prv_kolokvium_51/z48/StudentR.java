package z48;

import java.util.ArrayList;
import java.util.List;

public class StudentR implements Comparable<StudentR>{
    private String id;
    private String nasoka;
    private List<Integer> oceni;

    public StudentR(String id, String nasoka, List<Integer> oceni) {
        this.id = id;
        this.nasoka = nasoka;
        this.oceni = oceni;
    }

    public static StudentR createStudentR(String linija){
        String [] parts=linija.split("\\s+");
        String id=parts[0];
        String smer=parts[1];
        List<Integer> lista_otc=new ArrayList<>();
        for (int i=2;i<parts.length;i++){
            lista_otc.add(Integer.parseInt(parts[i]));
        }

        return new StudentR(id,smer,lista_otc);
    }

    public String getId() {
        return id;
    }

    public String getNasoka() {
        return nasoka;
    }

    public List<Integer> getOceni() {
        return oceni;
    }

    public double prosek(){
        return oceni.stream().mapToDouble(ocena->ocena.doubleValue()).average().orElse(0.0);
    }

    @Override
    public String toString() {
        return String.format("%s %.2f",id,prosek());
    }

    @Override
    public int compareTo(StudentR other) {
        if (Double.compare(this.prosek(),other.prosek())!=0){
            return Double.compare(other.prosek(),this.prosek());
        }
        else
            return other.id.compareTo(this.id);
    }

    public long brojach_10ki(){
        return oceni.stream().filter(ocena->ocena==10).count();
    }
}
