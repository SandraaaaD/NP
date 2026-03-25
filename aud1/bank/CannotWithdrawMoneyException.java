package bank;

public class CannotWithdrawMoneyException extends Exception {
//    public CannotWithdrawMoneyException(String message) {
//        super(message);
//    }
public CannotWithdrawMoneyException(double currentAmount, double amount) {
    super(String.format("Current amount: %.2f, Amount: %.2f", currentAmount, amount));
    }
}
