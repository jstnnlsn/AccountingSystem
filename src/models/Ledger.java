package models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Ledger {

    private static final ObservableList<Transaction> entries = FXCollections.observableArrayList();

    public static void addEntry(Transaction t) {
        entries.add(t);

        // Update balances
        if (t.getDebit() != null) {
            t.getDebit().setBalance(t.getDebit().getBalance() + t.getAmount());
            
        }

        if (t.getCredit() != null) {
            t.getCredit().setBalance(t.getCredit().getBalance() - t.getAmount());
        }
        
        AccountManager.triggerUpdate();

    }

    public static ObservableList<Transaction> getEntries() {
        return entries;
    }
}
