package bank;

public abstract class Account {
    private String accountOwner;
    private int id;
    private static int idSeed = 1;
    private double currentAmount;

    private AccountType accountType; //za da znajme od koj tip e intrest ili ne e interest

    public Account(String accountOwner, double currentAmount) {
        this.accountOwner = accountOwner;
        this.id = idSeed++; //sekvencijalen broj dodelen avtomatski
//        idSeed++;
//        this.id = idSeed;
        this.currentAmount = currentAmount;
    }

    public double getCurrentAmount() {
        return currentAmount;
    }

    public void addAmount(double amount) {
        this.currentAmount += amount;
    }

    public void withdrawAmount(double amount) throws CannotWithdrawMoneyException {
        if (currentAmount - amount >= 0) {
            this.currentAmount -= amount;
        }

        else {
            throw new CannotWithdrawMoneyException(currentAmount,amount);
        }

    }

    public abstract AccountType getAccountType();

    @Override
    public String toString() {
        return "Account{" +
                "accountOwner='" + accountOwner + '\'' +
                ", id=" + id +
                ", currentAmount=" + currentAmount +
                '}';
    }
}
