package zad1;

import java.util.Objects;

public class FlatAmountProvisionTransaction extends Transaction {
    private double FlatAmount;
    public FlatAmountProvisionTransaction(long fromId, long toId, double amount,double flatProvision) {
        super(fromId, toId, "FlatAmount", amount);
        this.FlatAmount = flatProvision;
    }

    public double getFlatAmount() {
        return FlatAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FlatAmountProvisionTransaction that = (FlatAmountProvisionTransaction) o;
        return Double.compare(FlatAmount, that.FlatAmount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(FlatAmount);
    }

    @Override
    public double sumaZaOdzemanje() {
        return getAmount()+FlatAmount;
    }
}
