package queue;

import java.util.ArrayList;
import java.util.List;

public class Queuee <T>{
    private List<QueueElement<T>> elements;

    public Queuee() {
        elements = new ArrayList<>();
    }

    public void add(T item, int priority) {
        QueueElement<T> newElement=new QueueElement<T>(priority,item);
        for(int i=0;i<elements.size();i++){
            if (newElement.compareTo(elements.get(i))>0){
                elements.add(i,newElement); //toj so e veke tamu ke go pomesti za edno nanapred
                return;

            }
        }
        elements.add(newElement);

    }

    public T remove(){ //ovaa remove i taa dolu se razlichni funkcii
        if (elements.isEmpty()) {
            return null; // редицата е празна
        }
        return elements.remove(0).getElement();
    }
}
