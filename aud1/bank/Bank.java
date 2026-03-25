package bank;

import java.util.Arrays;

public class Bank {
    private Account[] accounts;
    private int totalAccounts;
    private int maxAccounts;
    public Bank(int maxAccounts) {
        this.maxAccounts = maxAccounts;
        this.accounts = new Account[maxAccounts];
        this.totalAccounts = 0;
    }
    public void addAccount(Account account) { //mora vakov metod so dodava account i da ne  i e kazhano
        if(totalAccounts == maxAccounts) {
            accounts=Arrays.copyOf(accounts, maxAccounts*2);
            maxAccounts*=2;
        }

        accounts[totalAccounts] = account;
        totalAccounts++;
    }

    public double totalAssets(){
        double total=0;
        for(Account account:accounts){
            total+=account.getCurrentAmount();
        }
        return total;
    }

    public void addIntrestToAllAccounts(){
        for(Account account:accounts){
//            if(account instanceof IntrestBearingAccount){ za da ne e so instance of
            if(account.getAccountType().equals(AccountType.INTEREST)){
                IntrestBearingAccount intrestBearingAccount = (IntrestBearingAccount) account; //mora ova za da se pristapi do addInterest metodot
                intrestBearingAccount.addInterest();
            }
        }
    }


}
