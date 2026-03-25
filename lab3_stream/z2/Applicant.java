package z2;

import java.util.ArrayList;
import java.util.List;

public class Applicant implements Comparable<Applicant>{
    private int id;
    private String name;
    private double gpa;
    private List<SubjectWithGrade> subjectsWithGrade;
    private StudyProgramme studyProgramme;

    public Applicant(int id, String name, double gpa, List<SubjectWithGrade> subjectsWithGrade, StudyProgramme studyProgramme) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.subjectsWithGrade = subjectsWithGrade;
        this.studyProgramme = studyProgramme;
    }

    public static Applicant  createAndPutApplicant(String linija, List<StudyProgramme> studyProgrammes){
        String [] parts=linija.split(";");
        int id=Integer.parseInt(parts[0]);
        String name=parts[1];
        double gpa=Double.parseDouble(parts[2]);
        List<SubjectWithGrade> lista=new ArrayList<>();
        for (int i=3;i<parts.length-1;i+=2){
            String ime_predmet=parts[i];
            int grade=Integer.parseInt(parts[i+1]);

            lista.add(new SubjectWithGrade(ime_predmet,grade));
        }
        String kod_programa=parts[parts.length-1];

        StudyProgramme studyProgramme1=studyProgrammes.stream().filter(programa->programa.getCode().equals(kod_programa)).findFirst().orElse(null);
        Applicant applicant=new Applicant(id,name,gpa,lista,studyProgramme1);
        studyProgramme1.addApplicant(applicant);
        return applicant;

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public List<SubjectWithGrade> getSubjectsWithGrade() {
        return subjectsWithGrade;
    }

    public StudyProgramme getStudyProgramme() {
        return studyProgramme;
    }

    public void addSubjectAndGrade(String subject, int grade){
        getSubjectsWithGrade().add(new SubjectWithGrade(subject,grade));
    }

    public double calculatePoints(){
        double poeni=0.0;
        Faculty faculty=studyProgramme.getFaculty();
        List<String> soodvetni_predmeti=faculty.getAppropriateSubjects();
        for (SubjectWithGrade predmet:subjectsWithGrade){
            if (soodvetni_predmeti.contains(predmet.getSubject()))
                poeni+=(predmet.getGrade()*2);
            else
                poeni+=(predmet.getGrade()*1.2);

        }
        poeni+=(gpa*12);
        return poeni;
    }


    @Override
    public int compareTo(Applicant other) {
        return Double.compare(other.calculatePoints(),this.calculatePoints());
    }

    @Override
    public String toString() {
//        return String.format("Id: %d, Name: %s, GPA: %.1f - %.2f \n",id,name,gpa,calculatePoints());
        return "Id: "+id+",  Name: "+name+", GPA: "+gpa+" - "+calculatePoints()+" \n";
    }
}
