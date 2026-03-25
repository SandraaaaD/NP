package zad1;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Bank {
    private String name;
    private Account [] accounts;
    private double vkSumaTransferi;
    private double vkNaplatenaProvizija;
    public Bank(String name, Account[] accounts) {
        this.name = name;
//        this.accounts = accounts;
        this.accounts = Arrays.copyOf(accounts, accounts.length);;
        this.vkSumaTransferi = 0.0;
        this.vkNaplatenaProvizija = 0.0;
    }

    public String getName() {
        return name;
    }

    public Account[] getAccounts() {
        return accounts;
    }

    public double totalTransfers() {
        return vkSumaTransferi;
    }

    public double totalProvision() {
        return vkNaplatenaProvizija;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(name).append("\n\n");

        for (Account account : accounts) {
            sb.append(account.toString()).append("\n");
        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bank bank = (Bank) o;
        return Double.compare(vkSumaTransferi, bank.vkSumaTransferi) == 0 && Double.compare(vkNaplatenaProvizija, bank.vkNaplatenaProvizija) == 0 && Objects.equals(name, bank.name) && Objects.deepEquals(accounts, bank.accounts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, Arrays.hashCode(accounts), vkSumaTransferi, vkNaplatenaProvizija);
    }


    public Account najdiAkauntSporedId(long id) {
        for (Account a : accounts) {
            if (a.getId() == id) {
                return a;
            }
        }

        return null;
    }


    public boolean makeTransaction(Transaction t){
        Account accountFrom=najdiAkauntSporedId(t.getFromId());
        Account accountTo=najdiAkauntSporedId(t.getToId());
        if (accountFrom!=null && accountTo!=null) {
            if(t.sumaZaOdzemanje()<=accountFrom.getBalance()){
                accountFrom.setBalance(accountFrom.getBalance()-t.sumaZaOdzemanje());
                accountTo.setBalance(accountTo.getBalance()+t.getAmount());


                vkSumaTransferi+=t.getAmount();
                vkNaplatenaProvizija+=t.sumaZaOdzemanje()-t.getAmount();
                return true;


            }
        }

        return false;
    }

    public void forEachConditional (Predicate<Account> predicate, Consumer<Account> consumer){
        for (Account a : accounts) {
            if (predicate.test(a)){
                consumer.accept(a);
            }
        }
    }
}
