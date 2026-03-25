package calculator;

public class UnknownOperatorException extends Exception {
    public UnknownOperatorException(char operator) {
        super(String.format("This operation : %c is not valid", operator));
    }
}
