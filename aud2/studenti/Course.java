package studenti;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Course {
    private String name;
    private Student [] students;
    private int size;

    public Course(String name,int capacity) {
        this.name = name;

        this.size = 0;
        this.students = new Student [capacity];
    }


    public boolean enroll(Supplier<Student> supplier) {
        if (size >= students.length) {
            return false;
        }
        students[size++] = supplier.get();
        return true;
    }

    public void forEach(Consumer<Student> action) {
        for (int i = 0; i < size; i++) {
            action.accept(students[i]);
        }
    }

    //course.forEach(student -> System.out.println(student));

    public int count(Predicate<Student> condition){
        int brojac = 0;
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])) {
                brojac++;
            }
        }

        return brojac;
    }

    //int passed = course.count(student -> student.getGrade() > 5);
    //System.out.println("Passed: " + passed);

    public Student findFirst(Predicate<Student> condition){
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])) {
                return students[i];
            }
        }

        return null;
    }

    public Student [] filter(Predicate<Student> condition){
        Student [] filtrirana= new Student [count(condition)];
        int j=0;
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])) {
                filtrirana[j++]=students[i];
            }
        }

        return filtrirana;
    }

    public String [] mapToLabels(Function<Student, String> mapper){
        String [] tekstoj= new String [size];
        for (int i = 0; i < size; i++) {
            tekstoj[i]=mapper.apply(students[i]);
        }
        return tekstoj;
    }

    public void mutate(Consumer<Student> mutator) {
        for (int i = 0; i < size; i++) {
            mutator.accept(students[i]);
        }
    }

    public void conditionalMutate(Predicate<Student> condition, Consumer<Student> mutator){
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])) {
                mutator.accept(students[i]);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course: " + name + " (" + size + "/" + students.length + " students)");
        for (Student student : students) {
            sb.append(student.toString()).append("\n");
        }
        return sb.toString();

    }

    public String getName() {
        return name;
    }

    public Student[] getStudents() {
        return students;
    }

    public int getSize() {
        return size;
    }
}
