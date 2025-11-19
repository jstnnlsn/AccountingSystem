package models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SampleData {

    private static final ObservableList<Account> assets = FXCollections.observableArrayList();
    private static final ObservableList<Account> liabilitiesEquity = FXCollections.observableArrayList();

    static {
        
    }

    // Return assets list
    public static ObservableList<Account> getAssets() {
        return assets;
    }

    // Return liabilities + equity list
    public static ObservableList<Account> getLiabilitiesEquity() {
        return liabilitiesEquity;
    }

    // Compute totals
    public static double totalAssets() {
        return assets.stream().mapToDouble(Account::getBalance).sum();
    }

    public static double totalLiabilitiesEquity() {
        return liabilitiesEquity.stream().mapToDouble(Account::getBalance).sum();
    }
    
    public static ObservableList<Account> getAccounts() {
        ObservableList<Account> all = FXCollections.observableArrayList();
        all.addAll(assets);
        all.addAll(liabilitiesEquity);
        return all;
    }

}
