package z22;

import java.util.ArrayList;
import java.util.List;

public class Driver implements Comparable<Driver>{
    private String name;
    private List<String> laps;

    public Driver(String name, String lap1, String lap2, String lap3) {
        this.name = name;
        this.laps = new ArrayList<>();

        laps.add(lap1);
        laps.add(lap2);
        laps.add(lap3);
    }

    public static Driver createDriver(String line) {
        String[] parts = line.split("\\s+");
        String name = parts[0];
        String lap1 = parts[1];
        String lap2 = parts[2];
        String lap3 = parts[3];
        return new Driver(name, lap1, lap2, lap3);
    }

    public String getName() {
        return name;
    }

    public List<String> getLaps() {
        return laps;
    }

    public double celosnoVreme(String lap){
        String [] parts=lap.split(":");
        return Double.parseDouble(parts[0])*1000*60+Double.parseDouble(parts[1])*1000 + Double.parseDouble(parts[2]);

    }

    public String najdobro_od_trite(){
        double najmalo_vreme= laps.stream().mapToDouble(lap->celosnoVreme(lap)).min().orElse(0); //mora mapToDouble za min da ne sveti crveno

        return laps.stream().filter(lap->celosnoVreme(lap)==najmalo_vreme).findFirst().orElse("greshka");
    }



    @Override
    public int compareTo(Driver other) {
        return najdobro_od_trite().compareTo(other.najdobro_od_trite());
    }

    @Override
    public String toString() {
        return String.format("%s   %s",name,najdobro_od_trite());
    }
}

