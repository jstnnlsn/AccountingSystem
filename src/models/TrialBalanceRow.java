package models;

import javafx.beans.property.*;

public class TrialBalanceRow {

    private final StringProperty accountName;
    private final DoubleProperty debit;
    private final DoubleProperty credit;

    public TrialBalanceRow(String accountName, double debit, double credit) {
        this.accountName = new SimpleStringProperty(accountName);
        this.debit = new SimpleDoubleProperty(debit);
        this.credit = new SimpleDoubleProperty(credit);
    }

    public StringProperty accountNameProperty() {
        return accountName;
    }

    public DoubleProperty debitProperty() {
        return debit;
    }

    public DoubleProperty creditProperty() {
        return credit;
    }
}
