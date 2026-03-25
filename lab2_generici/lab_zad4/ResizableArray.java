package lab_zad4;

import java.util.ArrayList;
import java.util.Arrays;

public class ResizableArray <T>{
    private T[] niza;
    private int capacity;
    private int size;

    public ResizableArray(){
        this.size=0;
        this.capacity=10;
        this.niza = (T[]) new Object[capacity];//new T[capacity];
    }

    public void addElement(T element){

        if(niza.length==capacity){
            niza=Arrays.copyOf(niza, capacity*2);
            capacity*=2;
        }
        niza[size++]=element;
    }

    public boolean removeElement(T element){
        for (int i=0;i<niza.length;i++){
            if(niza[i]==element){
                ArrayList<T> lista=new ArrayList<>(Arrays.asList(niza));
                lista.remove(i);

                niza=lista.toArray(niza);
                size--;
                return true;
            }
        }
        return false;
    }




}
