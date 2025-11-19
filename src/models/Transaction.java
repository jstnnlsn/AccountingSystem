package models;

import javafx.beans.property.*;

public class Transaction {

    private final StringProperty date;
    private final StringProperty description;
    private final ObjectProperty<Account> debit;
    private final ObjectProperty<Account> credit;
    private final DoubleProperty amount;

    public Transaction(String date, String description, Account debit, Account credit, double amount) {
        this.date = new SimpleStringProperty(date);
        this.description = new SimpleStringProperty(description);
        this.debit = new SimpleObjectProperty<>(debit);
        this.credit = new SimpleObjectProperty<>(credit);
        this.amount = new SimpleDoubleProperty(amount);
    }

    // ======== Properties ========
    public StringProperty dateProperty() {
        return date;
    }

    public StringProperty descriptionProperty() {
        return description;
    }

    public ObjectProperty<Account> debitProperty() {
        return debit;
    }

    public ObjectProperty<Account> creditProperty() {
        return credit;
    }

    public DoubleProperty amountProperty() {
        return amount;
    }

    // ======== Getters ========
    public String getDate() {
        return date.get();
    }

    public String getDescription() {
        return description.get();
    }

    public Account getDebit() {
        return debit.get();
    }

    public Account getCredit() {
        return credit.get();
    }

    public double getAmount() {
        return amount.get();
    }

    // ======== Setters (needed for pairing logic) ========
    public void setDate(String d) {
        date.set(d);
    }

    public void setDescription(String desc) {
        description.set(desc);
    }

    public void setDebit(Account a) {
        debit.set(a);
    }

    public void setCredit(Account a) {
        credit.set(a);
    }

    public void setAmount(double v) {
        amount.set(v);
    }

    // ======== Convenience properties for TableView columns ========
    // These return ObservableValue<String> which works with setCellValueFactory lambdas
    public StringProperty getDebitNameProperty() {
        Account a = getDebit();
        return new SimpleStringProperty(a != null ? a.getName() : "");
    }

    public StringProperty getCreditNameProperty() {
        Account a = getCredit();
        return new SimpleStringProperty(a != null ? a.getName() : "");
    }

    @Override
    public String toString() {
        return "Transaction[date=" + getDate() +
                ", desc=" + getDescription() +
                ", debit=" + (getDebit() != null ? getDebit().getName() : "none") +
                ", credit=" + (getCredit() != null ? getCredit().getName() : "none") +
                ", amount=" + getAmount() + "]";
    }
}
