package calculator;

public class Calculator {
    private double result;
    private Strategy strategy;

    public Calculator(double result) {
        this.result = result;
    }

    public double getResult() {
        return result;
    }

    @Override
    public String toString() {
        return String.format("updated result = %.2f", result);
    }

    public String init() {
        return String.format("result = %.2f", result);
    }

    public String execute(char operator, double value) throws UnknownOperatorException{
        if (operator == '+') {
//            result += value;
            strategy=new Sobiranje();
        }
        else if (operator == '-') {
//            result -= value;
            strategy=new Odzemanje();
        }
        else if (operator == '*') {
//            result *= value;
            strategy=new Mnozhenje();
        }
        else if (operator == '/') {
//            result /= value;
            strategy=new Delenje();
        }

        else {
            throw new UnknownOperatorException(operator);
        }

        result = strategy.calculate(result, value);
        return String.format("result = %c %.2f = %.2f", operator,value, result);

    }




}
