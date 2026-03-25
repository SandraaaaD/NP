package lab_zad6;

import java.util.LinkedList;

public class Queue <T>{
    private LinkedList<Node<T>> queue;

    public Queue() {
        this.queue=new LinkedList<>();
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }

    public void enqueue(T element){
        if (!isEmpty()){
            Node<T> prv=queue.getFirst();
            Node<T> nov=new Node<>(element,prv);
            queue.add(0,nov);

        }
        else {
            Node<T> nov=new Node<>(element,null);
            queue.add(0,nov);
        }
    }

    public T dequeue() throws EmptyQueueException{
        if (!isEmpty()){
            T za_vrakanje=queue.getLast().getElement();

            queue.remove(queue.size()-1);

            return za_vrakanje;
        }

        else {
            throw new EmptyQueueException(String.format("Exception prazna redica vo dequeue"));
        }
    }

    public T peek() throws EmptyQueueException{
        if (!isEmpty())
            return queue.getFirst().getElement();
        else
            throw new EmptyQueueException(String.format("Exception prazna redica vo peek"));
    }

    public T inspect()throws EmptyQueueException{
        if (!isEmpty())
            return queue.getLast().getElement();
        else
            throw new EmptyQueueException(String.format("Exception prazna redica vo inspect"));

    }

    public int count(){
        return queue.size();
    }
}
