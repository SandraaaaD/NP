package z45;

import java.util.List;

public class Student {
    private String id;
    private List<Integer> labs_poeni;

    public Student(String id, List<Integer> labs_poeni) {
        this.id = id;
        this.labs_poeni = labs_poeni;
    }

    public String getId() {
        return id;
    }

    public List<Integer> getLabs_poeni() {
        return labs_poeni;
    }

    public double sumarni_poeni(){
        return labs_poeni.stream().mapToDouble(poen->poen.doubleValue()).sum()/10;
    }

    public boolean dali_potpis(){
        if (labs_poeni.size()<8){
            return false;
        }
        else
            return true;
    }

    @Override
    public String toString() {
        String odgovor;
        if (dali_potpis()==false)
            odgovor="NO";
        else
            odgovor="YES";

        return String.format("%s %s %.2f",id,odgovor,sumarni_poeni());
    }

    public int godina_studiranje(){
        return 10-Integer.parseInt(id.substring(1,2));
    }
}
