package controllers;

import models.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.ObservableList;
import java.time.LocalDate;

public class NewTransactionController {

    @FXML private DatePicker dateField;
    @FXML private TextField txtDescription;
    @FXML private ComboBox<Account> cmbDebit;
    @FXML private ComboBox<Account> cmbCredit;
    @FXML private TextField txtAmount;
    
    private Transaction editingTransaction = null;

    @FXML
    public void initialize() {

        // Load accounts
        ObservableList<Account> accounts = AccountManager.getAllAccounts();
        cmbDebit.setItems(accounts);
        cmbCredit.setItems(accounts);

        cmbDebit.setEditable(true);
        cmbCredit.setEditable(true);
        
        cmbDebit.setConverter(AccountManager.getStringConverter());
        cmbCredit.setConverter(AccountManager.getStringConverter());

        cmbDebit.setCellFactory(AccountManager.getAccountCellFactory());
        cmbCredit.setCellFactory(AccountManager.getAccountCellFactory());

    }

    @FXML
    private void addTransaction() {

        String date = (dateField.getValue() != null) ? dateField.getValue().toString() : null;
        String desc = txtDescription.getText().trim();
        String amountText = txtAmount.getText().trim();

        Account debitAcc = safeGetAccount(cmbDebit);
        Account creditAcc = safeGetAccount(cmbCredit);

        boolean debitSelected = debitAcc != null;
        boolean creditSelected = creditAcc != null;

        // VALIDATION
        if (editingTransaction == null) {

            // NEW → requires exactly one side
            if (date == null || desc.isEmpty() || amountText.isEmpty() ||
               (debitAcc == null && creditAcc == null) ||
               (debitAcc != null && creditAcc != null)) 
            {
                showAlert("Error", "Fill all fields and choose EITHER Debit OR Credit.");
                return;
            }

        } else {

            // EDIT MODE → allow debit-only OR credit-only OR even both empty (user can fix)
            if (date == null || desc.isEmpty() || amountText.isEmpty()) {
                showAlert("Error", "Date, description, and amount are required.");
                return;
            }
        }


        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (Exception e) {
            showAlert("Error", "Invalid amount.");
            return;
        }

        // If the user typed a new account name, resolve it
        if (debitAcc == null && !cmbDebit.getEditor().getText().isEmpty()) {
            debitAcc = resolveAccount(cmbDebit);
        }

        if (creditAcc == null && !cmbCredit.getEditor().getText().isEmpty()) {
            creditAcc = resolveAccount(cmbCredit);
        }

        // -----------------------------
        // EDIT MODE
        // -----------------------------
        if (editingTransaction != null) {

            Ledger.reverseEntry(editingTransaction);

            editingTransaction.setDate(date);
            editingTransaction.setDescription(desc);
            editingTransaction.setAmount(amount);
            editingTransaction.setDebit(debitAcc);
            editingTransaction.setCredit(creditAcc);

            Ledger.applyEntry(editingTransaction);

            showAlert("Updated", "Transaction updated successfully.");

            editingTransaction = null;
            clearFields();
            return;
        }

        // -----------------------------
        // ADD MODE
        // -----------------------------
        Transaction t = new Transaction(date, desc, debitAcc, creditAcc, amount);
        Ledger.addEntry(t);

        showAlert("Success", "Transaction added.");
        clearFields();
    }

    /** Resolves a typed account */
    private Account resolveAccount(ComboBox<Account> cmb) {

        String typedName = cmb.getEditor().getText().trim();

        for (Account a : cmb.getItems()) {
            if (a.getName().equalsIgnoreCase(typedName)) {
                return a;
            }
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("New Account");
        alert.setHeaderText("Account \"" + typedName + "\" does not exist.");
        alert.setContentText("Select account type:");

        ButtonType asset = new ButtonType("Asset");
        ButtonType liability = new ButtonType("Liability");
        ButtonType equity = new ButtonType("Equity");

        alert.getButtonTypes().setAll(asset, liability, equity);

        ButtonType result = alert.showAndWait().orElse(asset);

        AccountType type = (result == liability) ? AccountType.LIABILITY :
                           (result == equity) ? AccountType.EQUITY :
                           AccountType.ASSET;

        Account newAcc = AccountManager.addAccount(typedName, type);

        cmbDebit.setItems(AccountManager.getAllAccounts());
        cmbCredit.setItems(AccountManager.getAllAccounts());

        return newAcc;
    }

    public void loadTransactionForEdit(Transaction t) {

        editingTransaction = t;

        dateField.setValue(LocalDate.parse(t.getDate()));
        txtDescription.setText(t.getDescription());
        txtAmount.setText(String.valueOf(t.getAmount()));

        // Set debit if exists
        if (t.getDebit() != null) {
            cmbDebit.setValue(t.getDebit());
            cmbDebit.getEditor().setText(t.getDebit().getName());
        } else {
            cmbDebit.setValue(null);
            cmbDebit.getEditor().clear();
        }

        // Set credit if exists
        if (t.getCredit() != null) {
            cmbCredit.setValue(t.getCredit());
            cmbCredit.getEditor().setText(t.getCredit().getName());
        } else {
            cmbCredit.setValue(null);
            cmbCredit.getEditor().clear();
        }
    }


    @FXML
    private void clearFields() {
        dateField.setValue(null);
        txtDescription.clear();
        txtAmount.clear();

        cmbDebit.setValue(null);
        cmbDebit.getEditor().clear();
        cmbCredit.setValue(null);
        cmbCredit.getEditor().clear();
    }

    private void showAlert(String title, String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }
    
    private Account safeGetAccount(ComboBox<Account> cmb) {
        Object value = cmb.getValue();

        if (value instanceof Account) {
            return (Account) value;
        }

        // Value is a String typed into the editor
        String typed = cmb.getEditor().getText().trim();
        if (!typed.isEmpty()) {
            return resolveAccount(cmb); // Create/lookup the account
        }

        return null;
    }

}
