package z28;

abstract public class Employee implements Comparable<Employee>{
    private String id;
    private String level;

    public Employee(String id, String level) {
        this.id = id;
        this.level = level;
    }

    public String getId() {
        return id;
    }

    public String getLevel() {
        return level;
    }

    @Override
    abstract public String toString();

    abstract double plata();

    @Override
    public int compareTo(Employee other) {
        if (Double.compare(other.plata(),this.plata())!=0){
            return Double.compare(other.plata(),this.plata());
        }
        else
            return other.level.compareTo(this.level);
    }
}



