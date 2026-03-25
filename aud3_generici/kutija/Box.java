package kutija;//V - Value
//E - Element
//T - Type

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

public class Box <E> implements Drawable {
    private List<E> elements;
    public static Random random = new Random();

    public Box() {
        this.elements = new ArrayList<>();
    }

    public void add(E element){
        elements.add(element);
    }

    public boolean isEmpty(){
        return elements.isEmpty();
    }

    public E draw(){
        if(isEmpty()){
            return null;
        }
//        int index=random.nextInt(elements.size());
//        E element = elements.get(index);
//        elements.remove(element);
//        return element;

        return elements.remove(random.nextInt(elements.size()));
    }


    static void main(String[] args) {
        Box<Integer> box=new Box<Integer>();

        IntStream.range(0,100).forEach(i->box.add(i));
        IntStream.range(0,103).forEach(i->System.out.println(box.draw()));
    }

}
