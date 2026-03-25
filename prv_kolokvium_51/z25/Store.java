package z25;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Store {
    String ime;
    List<Dve_Ceni> ceni;


    public Store(String ime, List<Dve_Ceni> ceni) {
        this.ime = ime;
        this.ceni = ceni;
    }

    public static Store createStore(String linija){
        String [] parts=linija.split("\\s+");
        String imee=parts[0];
        List<Dve_Ceni> lista=new ArrayList<>();

        for (int i=1;i<parts.length;i++){
            String [] parts2=parts[i].split(":");
            lista.add(new Dve_Ceni(Integer.parseInt(parts2[1]),Integer.parseInt(parts2[0])));
        }

        return new Store(imee,lista);
    }

    public double averageDiscount(){
        return ceni.stream().map(cena->cena.popust()).mapToDouble(popusti->popusti.doubleValue()).average().orElse(0.0);
    }

    public double totalDiscount(){
        return ceni.stream().map(cena->cena.stara_minus_nova()).mapToDouble(cena_odz->cena_odz.doubleValue()).sum();
    }



    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append(ime+"\n")
                .append(String.format("Average discount: %.1f%%",averageDiscount()))
                .append("\n")
                .append(String.format("Total discount: %.0f",totalDiscount()))
                .append("\n");

        ceni=ceni.stream().sorted().collect(Collectors.toList());

        for (Dve_Ceni cena:ceni){
            sb.append(cena.toString());
        }

        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '\n') {
            sb.deleteCharAt(sb.length() - 1);
        }

        return sb.toString();
    }
}
