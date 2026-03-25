package bank;

public class PlatinumCheckingAccount extends InterestCheckingAccount{

    public PlatinumCheckingAccount(String accountOwner, double currentAmount) {
        super(accountOwner, currentAmount);
    }

    @Override
    public void addInterest() {
        addAmount(getCurrentAmount()*INTEREST_RATE*2); //intrest rate veke go nasledva
    }


}
