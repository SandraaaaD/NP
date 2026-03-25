package z25;

public class Dve_Ceni implements Comparable<Dve_Ceni>{
    int stara_cena;
    int nova_cena;

    public Dve_Ceni(int stara_cena, int nova_cena) {
        this.stara_cena = stara_cena;
        this.nova_cena = nova_cena;
    }

    public double popust(){
        return  Math.floor(((stara_cena - nova_cena) / (double)stara_cena) * 100);
    }

    public int stara_minus_nova(){
        return (stara_cena-nova_cena);
    }

    @Override
    public String toString() {
        return String.format("%2.0f%% %d/%d\n",Math.floor(popust()),nova_cena,stara_cena);
    }


    @Override
    public int compareTo(Dve_Ceni other) {
        if(Double.compare(other.popust(),this.popust())!=0){
            return Double.compare(other.popust(),this.popust());
        }

        else
            return Double.compare(other.stara_minus_nova(),this.stara_minus_nova());
    }
}
