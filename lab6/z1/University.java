package z1;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class University {

    private List<Department> departments;

    public University(List<Department> departments) {
        this.departments = departments;
    }


    public List<String> getAllCourseNames() {
        return departments.stream().flatMap(d->d.getCourses().stream().map(c->c.getName())).collect(Collectors.toList());
    }

    public List<Course> getCoursesWithMinCredits(int minCredits) {
        return departments.stream().flatMap(d->d.getCourses().stream().filter(c->c.getCredits()>=minCredits)).collect(Collectors.toList());
    }

    public int getTotalStudentCount() {
        return departments.stream().flatMap(d->d.getCourses().stream().map(c->c.getEnrolledStudents())).mapToInt(el->el.intValue()).sum();
        //vnatre vo flatmap samo map i stream mozhi drugoto sho treba nadvor
    }

    public Optional<Course> getHardestCourse() {
        return departments.stream().flatMap(d->d.getCourses().stream()).max(Comparator.comparing(Course::getDifficulty));
    }

    public Map<Integer, List<Course>> groupByDifficulty() {
        return departments.stream().flatMap(d->d.getCourses().stream()).collect(Collectors.groupingBy(
                c->c.getDifficulty(),
                HashMap::new,
                Collectors.toList()
        ));
    }

    public Map<String, Integer> getCourseEnrollmentMap() {
        return departments.stream().flatMap(d->d.getCourses().stream()).collect(Collectors.groupingBy(
                c->c.getCode(),
                HashMap::new,
                Collectors.summingInt(Course::getEnrolledStudents)
        ));
    }

//    public Map<String, Double> getAverageEnrollmentPerCourse() {
//        return departments.stream().flatMap(d->d.getCourses().stream()).collect(Collectors.groupingBy(
//                c->c.getCode(),
//                HashMap::new,
//                Collectors.averagingDouble(Course::getEnrolledStudents)
//        ));
//    }
    public double getAverageEnrollmentPerCourse(){
        return departments.stream().flatMap(d->d.getCourses().stream()).mapToDouble(c->c.getEnrolledStudents()).average().orElse(0);
    }

    public List<String> getSortedCourseCodes() {
        return departments.stream().flatMap(d->d.getCourses().stream().map(c->c.getCode())).sorted().collect(Collectors.toList());
    }

    public Map<String, List<String>> getDepartmentToCourseNames() {
        return departments.stream().collect(Collectors.groupingBy(
                Department::getName,
                TreeMap::new,
                Collectors.flatMapping(d->d.getCourses().stream().map(c->c.getName()),Collectors.toList())
        ));
    }

    public List<Course> getAllCourses() {
        return departments.stream().flatMap(d->d.getCourses().stream()).collect(Collectors.toList());
    }

    public Optional<Department> getMostPopularDepartment() {
        return departments.stream().max(Comparator.comparingInt(d->d.getCourses().stream().mapToInt(c->c.getEnrolledStudents()).sum()));
    }

    public Map<Integer, Integer> getStudentsByDifficulty() {
        return departments.stream().flatMap(d->d.getCourses().stream()).collect(Collectors.groupingBy(
                c->c.getDifficulty(),
                HashMap::new,
                Collectors.summingInt(c->c.getEnrolledStudents())
        ));
    }

    public List<Course> getCoursesByDifficultyRange(int min, int max) {
        return departments.stream().flatMap(d->d.getCourses().stream()).filter(c->c.getDifficulty()>=min && c.getDifficulty()<=max).collect(Collectors.toList());
    }

    public List<String> getPopularCourseCodes(int minStudents) {
        return departments.stream().flatMap(d->d.getCourses().stream()).filter(c->c.getEnrolledStudents()>=minStudents).map(c->c.getCode()).collect(Collectors.toList());
    }

    public Map<String, Integer> getTotalCreditsPerDepartment() {
        return departments.stream().collect(Collectors.groupingBy(
                d->d.getName(),
                HashMap::new,
                Collectors.summingInt(d->d.getCourses().stream().mapToInt(c->c.getCredits()).sum())
        ));
    }

    public List<Course> getTop3HardestCourses() {
        return departments.stream().flatMap(d->d.getCourses().stream()).sorted(Comparator.comparingInt(Course::getDifficulty).reversed()).limit(3).collect(Collectors.toList());
    }


    public Map<String, Double> getAverageDifficultyPerDepartment() {
        return departments.stream().collect(Collectors.groupingBy(
                d->d.getName(),
                HashMap::new,
                Collectors.averagingDouble(d->d.getCourses().stream().mapToDouble(c->c.getDifficulty()).average().orElse(0))
        ));
    }



    public IntSummaryStatistics getEnrollmentStatistics() {
        return departments.stream().flatMap(d->d.getCourses().stream()).mapToInt(c->c.getEnrolledStudents()).summaryStatistics();
    }


    public University mergeFourSmallestDepartments() {
        List<Department> sorted_dep=departments.stream().sorted(Comparator.comparing(d->d.getCourses().stream().mapToInt(c->c.getEnrolledStudents()).sum())).collect(Collectors.toList());

                List<Department> najmali_4=sorted_dep.stream().limit(4).collect(Collectors.toList());

        Department merged=najmali_4.stream()
                .reduce((d1,d2)->{
                    String name=d1.getName() + " & " + d2.getName();
                    List<Course> courses= Stream.concat(
                            d1.getCourses().stream(),
                            d2.getCourses().stream()
                    ).collect(Collectors.toList());


                    return new Department(name,courses);

                }).orElse(null);


        List<Department> remaining=sorted_dep.stream().skip(4).collect(Collectors.toList());

        List<Department> nova_krajna=new ArrayList<>();
        nova_krajna.add(merged);
        remaining.stream().forEach(d->nova_krajna.add(d));

        return new University(nova_krajna);


    }
}

