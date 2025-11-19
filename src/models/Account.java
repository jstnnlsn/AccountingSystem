package models;

import javafx.beans.property.*;

public class Account {

    private final StringProperty name;
    private final ObjectProperty<AccountType> type;
    private final DoubleProperty balance;

    public Account(String name, AccountType type, double balance) {
        this.name = new SimpleStringProperty(name);
        this.type = new SimpleObjectProperty<>(type);
        this.balance = new SimpleDoubleProperty(balance);
    }

    // NAME
    public String getName() {
        return name.get();
    }

    public void setName(String n) {
        name.set(n);
    }

    public StringProperty nameProperty() {
        return name;
    }

    // TYPE
    public AccountType getType() {
        return type.get();
    }

    public void setType(AccountType t) {
        type.set(t);
    }

    public ObjectProperty<AccountType> typeProperty() {
        return type;
    }

    // BALANCE
    public double getBalance() {
        return balance.get();
    }

    public void setBalance(double b) {
        balance.set(b);
    }

    public DoubleProperty balanceProperty() {
        return balance;
    }

    @Override
    public String toString() {
        return getName();
    }
}
