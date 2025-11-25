package models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Ledger {

    private static final ObservableList<Transaction> entries = FXCollections.observableArrayList();

    // ------------------------
    // ADD ENTRY
    // ------------------------
    public static void addEntry(Transaction t) {

        entries.add(t);

        // Apply only existing sides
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

    // ------------------------
    // REMOVE ENTRY
    // ------------------------
    public static void removeEntry(Transaction t) {

        // Reverse ONLY the sides that exist
        if (t.getDebit() != null) {
            t.getDebit().setBalance(t.getDebit().getBalance() - t.getAmount());
        }

        if (t.getCredit() != null) {
            t.getCredit().setBalance(t.getCredit().getBalance() + t.getAmount());
        }

        entries.remove(t);

        AccountManager.triggerUpdate();
    }

    // ------------------------
    // UPDATE ENTRY
    // ------------------------
    public static void updateEntry(Transaction oldT, Transaction newT) {

        // Reverse old transaction
        if (oldT.getDebit() != null) {
            oldT.getDebit().setBalance(oldT.getDebit().getBalance() - oldT.getAmount());
        }

        if (oldT.getCredit() != null) {
            oldT.getCredit().setBalance(oldT.getCredit().getBalance() + oldT.getAmount());
        }

        // Apply new transaction
        if (newT.getDebit() != null) {
            newT.getDebit().setBalance(newT.getDebit().getBalance() + newT.getAmount());
        }

        if (newT.getCredit() != null) {
            newT.getCredit().setBalance(newT.getCredit().getBalance() - newT.getAmount());
        }

        // Replace entry
        int index = entries.indexOf(oldT);
        entries.set(index, newT);

        AccountManager.triggerUpdate();
    }
    
 // ------------------------
 // SAFE REVERSE + APPLY (RE-ADDED)
 // ------------------------
 public static void reverseEntry(Transaction t) {
     if (t.getDebit() != null) {
         t.getDebit().setBalance(t.getDebit().getBalance() - t.getAmount());
     }

     if (t.getCredit() != null) {
         t.getCredit().setBalance(t.getCredit().getBalance() + t.getAmount());
     }
 }

 public static void applyEntry(Transaction t) {
     if (t.getDebit() != null) {
         t.getDebit().setBalance(t.getDebit().getBalance() + t.getAmount());
     }

     if (t.getCredit() != null) {
         t.getCredit().setBalance(t.getCredit().getBalance() - t.getAmount());
     }
 }


}
