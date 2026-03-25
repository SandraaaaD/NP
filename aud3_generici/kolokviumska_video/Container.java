package kolokviumska_video;

import java.util.ArrayList;
import java.util.List;

public class Container <T extends Weightable & Comparable<T >> implements Comparable<Container<T>>{
    List<T> elements;
    public Container(){
        elements = new ArrayList<>();
    }

    public void addElement(T elem){
        elements.add(elem);
    }

    public List<T> lighterThan(T elem){
//        List<T> novaLista = new ArrayList<>();
//        for (T t : elements){
//            if (t.compareTo(elem)<0){
//                novaLista.add(t);
//            }
//        }
//        return novaLista;

        List<T> novaListaa=elements.stream().filter(el->elem.compareTo(el)>0).toList();
        return novaListaa; //mozhi i direk
    }

    public List<T> between(T a,T b){
        return elements.stream().filter(el->el.compareTo(a)>0 && el.compareTo(b)<0).toList();
    }

    public double tezhinaContainer(){
//        double suma=0;
//        for (T elem : elements){
//            suma+=elem.getWeight();
//        }
//        return suma;

        return elements.stream().mapToDouble(el->el.getWeight()).sum();
    }


//    @Override
//    public int compareTo(Container<T> other) {
//        if(this.tezhinaContainer()==other.tezhinaContainer()){
//            return 0;
//        }
//        else if(other.tezhinaContainer()>this.tezhinaContainer()){
//            return -1;
//        }
//        else{
//            return 1;
//        }
//    }

    @Override
    public int compareTo(Container<T> other) {
        return Double.compare(tezhinaContainer(),other.tezhinaContainer());
    }
}
