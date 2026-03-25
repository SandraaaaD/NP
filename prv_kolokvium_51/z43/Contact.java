package z43;

public class Contact implements Comparable<Contact>{
    private String name;
    private String number;

    public Contact(String name, String number) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }


    @Override
    public int compareTo(Contact other) {
        if (this.name.compareTo(other.name)!=0)
            return this.name.compareTo(other.name);
        else
            return this.getNumber().compareTo(other.getNumber());
    }

    @Override
    public String toString() {
        return name+" "+number;
    }
}
