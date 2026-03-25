package z16;

import java.util.ArrayList;
import java.util.List;

public class Korisnik {
    String id;
    List<Item> items;

    public Korisnik(String id, List<Item> items) {
        this.id = id;
        this.items = items;
    }

    public String getId() {
        return id;
    }

    public List<Item> getItems() {
        return items;
    }

    public static Korisnik createKorisnik(String linija) throws AmountNotAllowedException{
        String [] parts=linija.split("\\s+");
        String idd=parts[0];

        List<Item> lista=new ArrayList<>();
        for (int i=1;i<parts.length;i+=2){
            int cena=Integer.parseInt(parts[i]);
            String tip=parts[i+1];




            lista.add(new Item(cena,tip));
        }

        Korisnik k=new Korisnik(idd,lista);
        double s= k.sumOfAmounts();
        if (s>3000)
            throw new AmountNotAllowedException(String.format("Receipt with amount %.0f is not allowed to be scanned",s));


        return new Korisnik(idd,lista);
    }

    public double sumOfAmounts(){

        return items.stream().mapToDouble(item->item.price).sum();
    }



    public double tax_return(){
        return items.stream().mapToDouble(item->item.povrat()).sum();
    }

    @Override
    public String toString() {
        return String.format("%s %.0f %.2f",id,sumOfAmounts(),tax_return());
    }
}
