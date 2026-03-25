package studenti;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class CourseDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Course course=new Course("NP",10);
        Supplier<Student> supplierNaStudent=()->{
            System.out.print("Enter student (index name grade attendance): ");
            String index = sc.next();
            String name = sc.next();
            int grade = sc.nextInt();
            int attendance = sc.nextInt();
            sc.nextLine();

            return new Student(index,name,grade,attendance);
        };  //dobro za reupotreba samo kreira student

        for (int i = 0; i < n; i++) {
            course.enroll(supplierNaStudent);
        }

        course.forEach(System.out::println);


        Predicate<Student> isPassing=s->s.getOcena()>=6;
        Predicate<Student> goodAtendance=s->s.getPrisustvo()>=70;
        Predicate<Student> PassingandGood=isPassing.and(goodAtendance);


        Student [] filtrirani=course.filter(PassingandGood);
        for (Student student : filtrirani) {
            System.out.println(student);
        }

        Student pogolemaOd9=course.findFirst(s->s.getOcena()>=9);

        Consumer<Student> consumer = s->s.setOcena(s.getOcena()+1);
        course.mutate(consumer);
        course.forEach(System.out::println);


        Predicate<Student> pred=s->s.getPrisustvo()>=90;
        course.conditionalMutate(pred,consumer);

    }


}
