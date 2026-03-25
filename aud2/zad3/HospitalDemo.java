package zad3;


import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class HospitalDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmergencyRoom er = new EmergencyRoom("University Clinic", 10);

        int n = sc.nextInt();
        sc.nextLine();

        //TODO: Supplier that reads line by line
        Supplier<Doctor> supplier= () -> {
            String linija=sc.nextLine().trim();
            String [] parts=linija.split("\\s+");
            int licanceNumber=Integer.parseInt(parts[0]);
            String name=parts[1];
            int level=Integer.parseInt(parts[2]);
            int patients=Integer.parseInt(parts[3]);

            Doctor doctor=new Doctor(licanceNumber,name,level,patients);
            return doctor;
        };
        //TODO: Add n doctors to treat using the supplier
        for (int i=0;i<n;i++) {
            er.treat(supplier);
        }

        sc.close(); // close scanner after done

        //TODO: Print all of the doctors with forEach
        System.out.println("\nDoctors that are treating:");
        er.forEach(System.out::println);

        //TODO: Print all doctors that treat using Consumer + forEach ---
        System.out.println("\n=== All Doctors ===");
        Consumer<Doctor> printer=d-> System.out.println(d);//System.out::println;
        er.forEach(printer);

        //TODO: Use Functional Interface to filter the good doctors ---
        Predicate<Doctor> predicate20=d->d.getPatients()>20;
        Predicate<Doctor> predicate7=d->d.getLevel()>=7;
        Predicate<Doctor> kombo=predicate20.and(predicate7);

        Doctor [] passing=er.filter(kombo);


        System.out.println("\n=== Doctors with higher number of patients and a higher level of expertise ===");
        for (Doctor d : passing)
            System.out.println(d);

        //TODO: Print the chief of the department (level = 10)
        System.out.println("\n=== Chief doctor (level = 10) ===");
        Doctor chief=er.findFirst(d->d.getLevel()==10);

        System.out.println(chief != null ? chief : "No chief found");

        //TODO: Increase the level of expertise for every doctor by 1
        System.out.println("\n=== Increase all expertise levels by 1 (max 10) ===");
        Consumer<Doctor> consumer = d->d.setLevel(d.getLevel()+1);
        er.mutate(consumer);
        er.forEach(System.out::println);


        //TODO: Conditional mutation: increase the level of expertise of every doctor that has more than 30 patients
        System.out.println("\n=== Increase the level of expertise of every doctor by 1 ===");
        Predicate<Doctor> predicate=d->d.getPatients()>30;
        er.conditionalMutate(predicate,consumer);
//        er.forEach(System.out::println);

        //TODO: Map doctors to labels in the format: Name: name, Level: level
        System.out.println("\n=== Map doctors to labels ===");

        String [] labeli=er.mapToLabels(d->"Name: "+d.getName()+", Level: "+d.getLevel());
        for (String labela:labeli)
            System.out.println(labela);

    }
}
