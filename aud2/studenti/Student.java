package studenti;

public class Student {
    private final String index;
    private String name;
    private int ocena;
    private int prisustvo;

    public Student(String index, String name, int ocena, int prisustvo) {
        this.index = index;
        this.name = name;
        this.ocena = ocena;
        this.prisustvo = prisustvo;
    }

    @Override
    public String toString() {
        return "Student: " + index + ", name: " + name + ", ocena: " + ocena+"\n";

    }

    public void setOcena(int ocena) {
        if (ocena>=5 && ocena<=10) {
            this.ocena = ocena;
        }
    }

    public String getIndex() {
        return index;
    }

    public String getName() {
        return name;
    }

    public int getOcena() {
        return ocena;
    }

    public int getPrisustvo() {
        return prisustvo;
    }
}
