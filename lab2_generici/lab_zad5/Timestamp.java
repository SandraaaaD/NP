package lab_zad5;

import java.time.LocalDateTime;
import java.util.Objects;

public class Timestamp <T> implements Comparable<Timestamp<T>>{
    private final LocalDateTime time;
    private final T element;

    public Timestamp(LocalDateTime time, T element) {
        this.time = time;
        this.element = element;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public T getElement() {
        return element;
    }


    @Override
    public int compareTo(Timestamp<T> other) {
        return this.time.compareTo(other.time);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Timestamp<?> timestamp = (Timestamp<?>) o;
        return Objects.equals(time, timestamp.time);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(time);
    }

    @Override
    public String toString() {
        return String.format("%s %s", time, element);
    }
}
