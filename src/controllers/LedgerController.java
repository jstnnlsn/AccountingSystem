package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import models.Ledger;
import models.Transaction;

public class LedgerController {

    @FXML private TableView<Transaction> tblLedger;

    @FXML private TableColumn<Transaction, String> colDate;
    @FXML private TableColumn<Transaction, String> colDescription;
    @FXML private TableColumn<Transaction, String> colDebit;
    @FXML private TableColumn<Transaction, String> colCredit;
    @FXML private TableColumn<Transaction, Double> colAmount;

    @FXML
    public void initialize() {

        // Bind table columns
        colDate.setCellValueFactory(data -> data.getValue().dateProperty());
        colDescription.setCellValueFactory(data -> data.getValue().descriptionProperty());
        colDebit.setCellValueFactory(data -> data.getValue().getDebitNameProperty());
        colCredit.setCellValueFactory(data -> data.getValue().getCreditNameProperty());
        colAmount.setCellValueFactory(data -> data.getValue().amountProperty().asObject());

        // Load ledger entries
        tblLedger.setItems(Ledger.getEntries());
    }
}
