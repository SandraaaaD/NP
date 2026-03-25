package z2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Objects;

public class EnrollmentsIO {

    public static void printRanked(List<Faculty> faculties) {
        for (Faculty faculty:faculties){
            System.out.print(faculty);
        }
    }

    public static void readEnrollments(List<StudyProgramme> studyProgrammes, InputStream inputStream) {
        BufferedReader reader=new BufferedReader(new InputStreamReader(inputStream));
        reader.lines().filter(Objects::nonNull).forEach(red->Applicant.createAndPutApplicant(red,studyProgrammes));
    }
}
