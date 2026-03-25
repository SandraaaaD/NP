package calculator;

public class Odzemanje implements Strategy {
    @Override
    public double calculate(double num1, double num2) {
        return num1-num2;
    }
}
