package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.*;

public class BalanceSheetController {

    @FXML private TableView<Account> tblAssets;
    @FXML private TableColumn<Account, String> colAssetName;
    @FXML private TableColumn<Account, Number> colAssetAmount;

    @FXML private TableView<Account> tblLiabEquity;
    @FXML private TableColumn<Account, String> colLEName;
    @FXML private TableColumn<Account, Number> colLEAmount;

    @FXML private Label lblTotalAssets;
    @FXML private Label lblTotalLE;

    @FXML
    public void initialize() {

        // ASSETS TABLE
        colAssetName.setCellValueFactory(data -> data.getValue().nameProperty());
        colAssetAmount.setCellValueFactory(data -> data.getValue().balanceProperty());

        tblAssets.setItems(AccountManager.getAssets());

        // LIABILITIES + EQUITY TABLE
        colLEName.setCellValueFactory(data -> data.getValue().nameProperty());
        colLEAmount.setCellValueFactory(data -> data.getValue().balanceProperty());

        tblLiabEquity.setItems(AccountManager.getLiabilitiesEquity());

        refreshTotals();
    }

    public void refreshTotals() {
        lblTotalAssets.setText("Total Assets: " + AccountManager.totalAssets());
        lblTotalLE.setText("Total Liabilities and Equity: " + AccountManager.totalLiabilitiesEquity());
    }
    
    @FXML
    private void printReport() {
        System.out.println("Print report clicked — implement PDF export here.");
    }

}
