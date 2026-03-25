package lab_zad7;

public class ComplexNumber <T extends Number,U extends Number> implements Comparable<ComplexNumber<T,U>>{
    private T real;
    private U imaginary;

    public ComplexNumber(T real, U imaginary) { //ako beshe T T ke morashe od ist tip vaka mozhi od razlichni
        this.real = real;
        this.imaginary = imaginary;
    }

    public T getReal() {
        return real;
    }

    public U getImaginary() {
        return imaginary;
    }

    public double modul(){
        return Math.sqrt(Math.pow(real.doubleValue(),2)+Math.pow(imaginary.doubleValue(),2));
    }

    @Override
    public int compareTo(ComplexNumber<T, U> other) {
        return Double.compare(this.modul(),other.modul());
    }
    @Override
    public String toString() {
        if (this.imaginary.doubleValue()<0){
            return String.format("%.2f%.2fi",real.doubleValue(),imaginary.doubleValue());
        }
        else {
            return String.format("%.2f+%.2fi",real.doubleValue(),imaginary.doubleValue());
        }

    }
}
