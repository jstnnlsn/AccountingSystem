package controllers;

import models.Account;
import models.AccountManager;
import models.AccountType;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AccountsController {

    @FXML private TableView<Account> tblAccounts;
    @FXML private TableColumn<Account, String> colName;
    @FXML private TableColumn<Account, AccountType> colType;
    @FXML private TableColumn<Account, Double> colBalance;

    @FXML
    public void initialize() {

        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colBalance.setCellValueFactory(new PropertyValueFactory<>("balance"));

        // Load real accounts from AccountManager
        tblAccounts.setItems(AccountManager.getAllAccounts());

        // Refresh automatically whenever accounts update
        AccountManager.setOnAccountsUpdated(() -> {
            tblAccounts.refresh();
        });

        // Row coloring
        tblAccounts.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Account item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setStyle("");
                    return;
                }

                switch (item.getType()) {
                    case ASSET -> setStyle("-fx-background-color: #d7f4cf;");
                    case LIABILITY -> setStyle("-fx-background-color: #fce5cd;");
                    case EQUITY -> setStyle("-fx-background-color: #d9d2e9;");
                    case INCOME -> setStyle("-fx-background-color: #cfe2f3;");
                    case EXPENSE -> setStyle("-fx-background-color: #f4cccc;");
                    default -> setStyle("");
                }
            }
        });
    }
}
