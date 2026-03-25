package alien;

import java.util.Arrays;

public class AlienPack {
    private Alien[] aliens;
    private int total;
    private int max;

    public AlienPack(int max)
    {
        this.max = max;
        this.aliens = new Alien[max];
        this.total = 0;
    }

    public void addAlien(Alien alien) {
        if(total == max) {
            aliens= Arrays.copyOf(aliens, max*2);
            max*=2;
        }

        aliens[total] = alien;
        total++;
    }

    public double totalDamage(){
        double suma=0;
        for(Alien alien:aliens){
            suma+=alien.getDamage();
        }
        return suma;
    }
}
