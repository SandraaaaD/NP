package z_ana_generici;

import java.util.ArrayList;
import java.util.List;

public class Ledger <T extends Quantifiable & Comparable<? super T>> implements Comparable<Ledger<T>>{
    private List<T> lista;

    public Ledger() {
        this.lista=new ArrayList<>();
    }

    public void put(T item){
        if (item!=null)
            lista.add(item);
    }


    public double sum(){
        return lista.stream().mapToDouble(el->el.amount()).sum();
    }


    @Override
    public int compareTo(Ledger<T> other) {
        return Double.compare(other.sum(),this.sum());
    }
}
