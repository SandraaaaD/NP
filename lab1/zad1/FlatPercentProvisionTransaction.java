package zad1;

import java.util.Objects;

public class FlatPercentProvisionTransaction extends Transaction {
    private int percent;
    public FlatPercentProvisionTransaction(long fromId, long toId, double amount, int centsPerDolar) {
        super(fromId, toId, "FlatPercent", amount);
        this.percent = centsPerDolar;
    }

    public int getPercent() {
        return percent;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FlatPercentProvisionTransaction that = (FlatPercentProvisionTransaction) o;
        return percent == that.percent;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(percent);
    }

    @Override
    public double sumaZaOdzemanje() {
        return getAmount()+((getAmount()*percent)/100);
    }


}

