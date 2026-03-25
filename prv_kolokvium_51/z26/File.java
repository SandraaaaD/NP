package z26;

import java.time.LocalDateTime;

public class File implements Comparable<File>{
    private String name;
    private int size;
    private LocalDateTime vreme_kreiranje;
    private char folder;

    public File(String name, int size, LocalDateTime vreme_kreiranje,char folder) {
        this.name = name;
        this.size = size;
        this.vreme_kreiranje = vreme_kreiranje;
        this.folder=folder;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public LocalDateTime getVreme_kreiranje() {
        return vreme_kreiranje;
    }

    public char getFolder() {
        return folder;
    }

    @Override
    public String toString() {
        return String.format("%-10s %5dB %s",name,size,vreme_kreiranje);
    }

    @Override
    public int compareTo(File other) {
        if (this.vreme_kreiranje.compareTo(other.vreme_kreiranje)!=0)
            return this.vreme_kreiranje.compareTo(other.vreme_kreiranje);
        else if(this.name.compareTo(other.name)!=0)
            return this.name.compareTo(other.name);
        else
            return Integer.compare(this.size,other.size);

    }
}
