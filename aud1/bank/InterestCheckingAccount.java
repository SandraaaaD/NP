package bank;

public class InterestCheckingAccount extends Account implements IntrestBearingAccount {
    public static final double INTEREST_RATE = 0.03;

    public InterestCheckingAccount(String accountOwner, double currentAmount) {
        super(accountOwner, currentAmount);
    }

    @Override
    public void addInterest() {
        addAmount(getCurrentAmount()*INTEREST_RATE); //getter oti e private vo roditel klasata
        //intrest rate kako promenliva za da ne treba istoto  da go pishime vo funkcii nadolu
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.INTEREST;
    }
}
