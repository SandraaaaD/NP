package z45;

import java.util.*;
import java.util.stream.Collectors;

class ComparatorPoeniPaIndeks implements Comparator<Student> {

    @Override
    public int compare(Student o1, Student o2) {
        if (Double.compare(o1.sumarni_poeni(),o2.sumarni_poeni())!=0){
            return Double.compare(o1.sumarni_poeni(),o2.sumarni_poeni());
        }
        else
            return o1.getId().compareTo(o2.getId());
    }
}

class ComparatorIndeksPaSumarni implements Comparator<Student>{

    @Override
    public int compare(Student o1, Student o2) {
        if (o1.getId().compareTo(o2.getId())!=0){
            return o1.getId().compareTo(o2.getId());
        }
        else
            return Double.compare(o1.sumarni_poeni(),o2.sumarni_poeni());
    }
}

public class LabExercises {
    private List<Student> lista_students;

    public LabExercises() {
        this.lista_students=new ArrayList<>();
    }

    public void addStudent (Student student){
        lista_students.add(student);
    }

    public void printByAveragePoints (boolean ascending, int n){
        if (ascending){
            lista_students.stream().sorted(new ComparatorPoeniPaIndeks()).limit(n).forEach(student -> System.out.println(student));
        }

        else{
            lista_students.stream().sorted(new ComparatorPoeniPaIndeks().reversed()).limit(n).forEach(student -> System.out.println(student));
        }
    }


    public List<Student> failedStudents (){
        return lista_students.stream().filter(student -> student.dali_potpis()==false).sorted(new ComparatorIndeksPaSumarni()).collect(Collectors.toList());
    }


    public Map<Integer,Double> getStatisticsByYear(){
        return lista_students.stream().filter(s->s.dali_potpis()==true).collect(Collectors.groupingBy(
                student -> student.godina_studiranje(),
                TreeMap::new,
                Collectors.averagingDouble(student->student.sumarni_poeni())
        ));
    }


}
