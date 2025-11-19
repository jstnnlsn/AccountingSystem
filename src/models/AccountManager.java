package models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AccountManager {

    private static final ObservableList<Account> accounts = FXCollections.observableArrayList();

    private static Runnable onAccountsUpdated;

    public static void setOnAccountsUpdated(Runnable callback) {
        onAccountsUpdated = callback;
    }

    private static void notifyUpdate() {
        if (onAccountsUpdated != null) {
            onAccountsUpdated.run();
        }
    }
    
    public static void triggerUpdate() {
        notifyUpdate();
    }

    public static void addAccount(Account a) {
        accounts.add(a);
        notifyUpdate();
    }

    public static ObservableList<Account> getAllAccounts() {
        return accounts;
    }

    public static ObservableList<Account> getAssets() {
        return accounts.filtered(a -> a.getType() == AccountType.ASSET);
    }

    public static ObservableList<Account> getLiabilitiesEquity() {
        return accounts.filtered(a ->
                a.getType() == AccountType.LIABILITY ||
                a.getType() == AccountType.EQUITY
        );
    }

    public static double totalAssets() {
        return getAssets().stream().mapToDouble(Account::getBalance).sum();
    }

    public static double totalLiabilitiesEquity() {
        return getLiabilitiesEquity().stream().mapToDouble(Account::getBalance).sum();
    }
    
    public static Account addAccount(String name, AccountType type) {

        // Check if exists
        for (Account a : accounts) {
            if (a.getName().equalsIgnoreCase(name)) {
                return a;
            }
        }

        // Create new with starting balance = 0
        Account newAcc = new Account(name, type, 0.0);
        accounts.add(newAcc);
        notifyUpdate();
        return newAcc;
    }
    

}
