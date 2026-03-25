package z29vtorpat;

public abstract class EmployeeBase implements Employee{
    String id;
    public String level;
    double totalBonus ;

    public EmployeeBase(String id, String level) {
        this.id = id;
        this.level = level;
        this.totalBonus=0.0;
    }

    @Override
    public String toString() {
        return String.format (" Employee ID: %s Level : %s Salary : %.2f", id , level , getPlata() + totalBonus) ;
    }

    @Override
    public String getLevel() {
        return level;
    }
}
