package z2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudyProgramme implements Comparable<StudyProgramme>{
    private String code;
    private String name;
    private Faculty faculty;
    private int numPublicQuota;
    private int numPrivateQuota;
    private int enrolledInPublicQuota;
    private int enrolledInPrivateQuota;
    private List<Applicant> applicants;

    private List<Applicant> primeni_drzhavna;
    private List<Applicant> primeni_privatna;
    private List<Applicant> odbieni;


    public StudyProgramme(String code, String name, Faculty faculty, int numPublicQuota, int numPrivateQuota) {
        this.code = code;
        this.name = name;
        this.faculty = faculty;
        this.numPublicQuota = numPublicQuota;
        this.numPrivateQuota = numPrivateQuota;
        this.applicants=new ArrayList<>();

        this.primeni_drzhavna=new ArrayList<>();
        this.primeni_privatna=new ArrayList<>();
        this.odbieni=new ArrayList<>();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public int getNumPublicQuota() {
        return numPublicQuota;
    }

    public int getNumPrivateQuota() {
        return numPrivateQuota;
    }

    public int getEnrolledInPublicQuota() {
        return enrolledInPublicQuota;
    }

    public int getEnrolledInPrivateQuota() {
        return enrolledInPrivateQuota;
    }

    public List<Applicant> getApplicants() {
        return applicants;
    }

    public void addApplicant(Applicant applicant){
        applicants.add(applicant);
    }



    public void calculateEnrollmentNumbers(){
        applicants=applicants.stream().sorted().collect(Collectors.toList());

        if (applicants.size()<=numPublicQuota){
            primeni_drzhavna=applicants;

            enrolledInPublicQuota=applicants.size(); //primeni_drzhavna.size()
            enrolledInPrivateQuota=0;
        }

        else {
            primeni_drzhavna=applicants.stream().limit(numPublicQuota).collect(Collectors.toList());
            enrolledInPublicQuota=numPublicQuota;

            if (applicants.size()<=numPublicQuota+numPrivateQuota){
                primeni_privatna=applicants.stream().skip(numPublicQuota).collect(Collectors.toList());
                enrolledInPrivateQuota=primeni_privatna.size();
            }
            else {
                primeni_privatna=applicants.stream().skip(numPublicQuota).limit(numPrivateQuota).collect(Collectors.toList());
                enrolledInPrivateQuota=primeni_privatna.size();

                odbieni=applicants.stream().skip(numPublicQuota+numPrivateQuota).collect(Collectors.toList());
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append("Name: "+name+"\n");
        sb.append("Public Quota: "+"\n");
        for (Applicant applicant:primeni_drzhavna){
            sb.append(applicant.toString());
        }
        sb.append("Private Quota: "+"\n");
        for (Applicant applicant:primeni_privatna){
            sb.append(applicant.toString());
        }
        sb.append("Rejected: "+"\n");
        for (Applicant applicant:odbieni){
            sb.append(applicant.toString());
        }
        return sb.toString();
    }

    public double fjaSort(){
        return ((double)(enrolledInPublicQuota+enrolledInPrivateQuota)/(numPublicQuota+numPrivateQuota))*100;
    }

    @Override
    public int compareTo(StudyProgramme other) {
        if (Double.compare(other.fjaSort(),this.fjaSort())!=0)
            return Double.compare(other.fjaSort(),this.fjaSort());
        else
            return this.getName().compareTo(other.getName());


    }


//    public List<List<Applicant>> fja (List<Applicant> products, int pagesize){
//        int stranica=0;
//        for (int i=0;i<products.size();i++){
//
//            for (int j=0;j<pagesize;j++){
//
//            }
//
//        }
//
//    }
}
