package queue;

public class QueueElement<T> implements Comparable<QueueElement<T>>{
    private int priority;
    private T element;

    public QueueElement(int priority, T element) {
        this.priority = priority;
        this.element = element;
    }

    public int getPriority() {
        return priority;
    }

    public T getElement() {
        return element;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setElement(T element) {
        this.element = element;
    }

    @Override
    public String toString() {
        return "QueueElement{" + "priority=" + priority + ", element=" + element + '}';
    }

    @Override
    public int compareTo(QueueElement<T> other) { //this<other = negativen
        return Integer.compare(this.priority,other.priority);
    }
}
