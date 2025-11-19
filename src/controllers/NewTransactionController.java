package controllers;

import models.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class NewTransactionController {

    @FXML private DatePicker dateField;
    @FXML private TextField txtDescription;
    @FXML private ComboBox<Account> cmbDebit;
    @FXML private ComboBox<Account> cmbCredit;
    @FXML private TextField txtAmount;

    @FXML
    public void initialize() {

        // Load existing accounts (assets, liabilities, equity)
        ObservableList<Account> accounts = AccountManager.getAllAccounts();
        cmbDebit.setItems(accounts);
        cmbCredit.setItems(accounts);

        // Allow typing NEW account names
        cmbDebit.setEditable(true);
        cmbCredit.setEditable(true);
    }


    @FXML
    private void addTransaction() {

        String date = (dateField.getValue() != null) ? dateField.getValue().toString() : null;
        String desc = txtDescription.getText().trim();
        String amountText = txtAmount.getText().trim();

        boolean debitSelected = !cmbDebit.getEditor().getText().isEmpty();
        boolean creditSelected = !cmbCredit.getEditor().getText().isEmpty();

        // Validation
        if (date == null || desc.isEmpty() || amountText.isEmpty() || !(debitSelected ^ creditSelected)) {
            showAlert("Error", "Fill all fields and choose EITHER Debit OR Credit.");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (Exception e) {
            showAlert("Error", "Invalid amount.");
            return;
        }

        // Determine selected account (new or existing)
        Account debitAccount = null;
        Account creditAccount = null;

        if (debitSelected) {
            debitAccount = resolveAccount(cmbDebit);
        }

        if (creditSelected) {
            creditAccount = resolveAccount(cmbCredit);
        }

        // Create one-sided transaction
        Transaction t = new Transaction(date, desc, debitAccount, creditAccount, amount);
        Ledger.addEntry(t);

        showAlert("Success", "Transaction added.");

        clearFields();
    }


    /** Create new account if user typed one */
    private Account resolveAccount(ComboBox<Account> cmb) {

        String typedName = cmb.getEditor().getText().trim();

        // User picked existing account
        for (Account a : cmb.getItems()) {
            if (a.getName().equalsIgnoreCase(typedName)) {
                return a;
            }
        }

        // It is a NEW account → Ask user what type it is
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("New Account");
        alert.setHeaderText("Account \"" + typedName + "\" does not exist.");
        alert.setContentText("Select account type:");

        ButtonType asset = new ButtonType("Asset");
        ButtonType liability = new ButtonType("Liability");
        ButtonType equity = new ButtonType("Equity");

        alert.getButtonTypes().setAll(asset, liability, equity);

        ButtonType result = alert.showAndWait().orElse(asset);

        AccountType type;
        if (result == asset) type = AccountType.ASSET;
        else if (result == liability) type = AccountType.LIABILITY;
        else type = AccountType.EQUITY;

        // Create and register new account
        Account newAcc = AccountManager.addAccount(typedName, type);

        // Refresh dropdowns
        cmbDebit.setItems(AccountManager.getAllAccounts());
        cmbCredit.setItems(AccountManager.getAllAccounts());

        return newAcc;
    }


    @FXML
    private void clearFields() {
        dateField.setValue(null);
        txtDescription.clear();
        cmbDebit.setValue(null);
        cmbDebit.getEditor().clear();
        cmbCredit.setValue(null);
        cmbCredit.getEditor().clear();
        txtAmount.clear();
    }


    private void showAlert(String title, String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }
}
