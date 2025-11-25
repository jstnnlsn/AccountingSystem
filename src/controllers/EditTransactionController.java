package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import models.*;

public class EditTransactionController {

    @FXML private TextField txtDate;
    @FXML private TextField txtDescription;
    @FXML private ComboBox<Account> cmbDebit;
    @FXML private ComboBox<Account> cmbCredit;
    @FXML private TextField txtAmount;
    @FXML private Button btnSave;

    private Transaction originalTransaction;

    public void initialize() {
        cmbDebit.setItems(AccountManager.getAllAccounts());
        cmbCredit.setItems(AccountManager.getAllAccounts());
        
        cmbDebit.setConverter(AccountManager.getStringConverter());
        cmbCredit.setConverter(AccountManager.getStringConverter());

        cmbDebit.setCellFactory(AccountManager.getAccountCellFactory());
        cmbCredit.setCellFactory(AccountManager.getAccountCellFactory());


        btnSave.setOnAction(e -> saveChanges());
    }

    public void setTransaction(Transaction t) {
        originalTransaction = t;

        txtDate.setText(t.getDate());
        txtDescription.setText(t.getDescription());
        txtAmount.setText(String.valueOf(t.getAmount()));

        cmbDebit.setValue(t.getDebit());
        cmbCredit.setValue(t.getCredit());
    }

    private void saveChanges() {
        try {
            String date = txtDate.getText();
            String desc = txtDescription.getText();
            double amount = Double.parseDouble(txtAmount.getText());
            Account debit = cmbDebit.getValue();
            Account credit = cmbCredit.getValue();

            // NEW VALIDATION: allow one-sided transactions
            if (debit == null && credit == null) {
                new Alert(Alert.AlertType.ERROR,
                    "At least one account (Debit or Credit) must be selected.").show();
                return;
            }

            Transaction newT = new Transaction(date, desc, debit, credit, amount);

            // Apply ledger update
            Ledger.updateEntry(originalTransaction, newT);

            AccountManager.triggerUpdate();

            // Close window
            Stage stage = (Stage) btnSave.getScene().getWindow();
            stage.close();

        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR,
                "Invalid input: " + ex.getMessage()).show();
        }
    }

}
