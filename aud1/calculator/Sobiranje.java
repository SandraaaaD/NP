package calculator;

public class Sobiranje implements Strategy {
    @Override
    public double calculate(double num1, double num2) {
        return num1 + num2;
    }
}
