package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.*;

public class TrialBalanceController {

    @FXML private TableView<TrialBalanceRow> tblTrialBalance;
    @FXML private TableColumn<TrialBalanceRow, String> colAccount;
    @FXML private TableColumn<TrialBalanceRow, Double> colDebit;
    @FXML private TableColumn<TrialBalanceRow, Double> colCredit;
    @FXML private Label lblTotals;

    @FXML
    public void initialize() {

        colAccount.setCellValueFactory(data -> data.getValue().accountNameProperty());
        colDebit.setCellValueFactory(data -> data.getValue().debitProperty().asObject());
        colCredit.setCellValueFactory(data -> data.getValue().creditProperty().asObject());

        // Load initial values
        loadTrialBalance();

        // 🔥 Real-time update listener
        AccountManager.setOnAccountsUpdated(() -> loadTrialBalance());
    }

    private void loadTrialBalance() {
        tblTrialBalance.getItems().clear();

        double totalDebit = 0;
        double totalCredit = 0;

        for (Account acc : AccountManager.getAllAccounts()) {

            double bal = acc.getBalance();
            double debit = 0;
            double credit = 0;

            switch (acc.getType()) {
                case ASSET:
                case EXPENSE:
                    if (bal >= 0) debit = bal;
                    else credit = -bal;
                    break;

                case LIABILITY:
                case EQUITY:
                case INCOME:
                    if (bal >= 0) credit = bal;
                    else debit = -bal;
                    break;
            }

            tblTrialBalance.getItems().add(new TrialBalanceRow(acc.getName(), debit, credit));

            totalDebit += debit;
            totalCredit += credit;
        }

        lblTotals.setText(
            String.format("Total Debit: %.2f     Total Credit: %.2f", totalDebit, totalCredit)
        );
    }
}
