package z2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Faculty implements Comparable<Faculty>{
    private String shortName;
    private List<String> appropriateSubjects;
    private List<StudyProgramme> studyProgrammes;

    public Faculty(String shortName) {
        this.shortName = shortName;
        this.appropriateSubjects=new ArrayList<>();
        this.studyProgrammes=new ArrayList<>();
    }


    public void addSubject(String subject) {
        appropriateSubjects.add(subject);
    }

    public void addStudyProgramme(StudyProgramme si) {
        studyProgrammes.add(si);
    }

    public String getShortName() {
        return shortName;
    }

    public List<String> getAppropriateSubjects() {
        return appropriateSubjects;
    }

    public List<StudyProgramme> getStudyProgrammes() {
        return studyProgrammes;
    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();

        sb.append("Faculty: "+shortName+"\n");
        sb.append("Subjects: "+ appropriateSubjects+"\n");
        sb.append("Study Programmes:"+"\n");
        for (StudyProgramme studyProgramme:studyProgrammes.stream().sorted().collect(Collectors.toList())){
            sb.append(studyProgramme.toString());
        }

        return sb.toString();

    }

    @Override
    public int compareTo(Faculty other) {
        if (Integer.compare(this.appropriateSubjects.size(),other.appropriateSubjects.size())!=0)
            return Integer.compare(this.appropriateSubjects.size(),other.appropriateSubjects.size());
        else
            return this.shortName.compareTo(other.shortName);
    }
}
