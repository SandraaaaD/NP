package calculator;

public class Delenje implements Strategy {
    @Override
    public double calculate(double num1, double num2) {
        if (num2!=0)
            return num1 / num2;
        else
            return num1;
    }
}
