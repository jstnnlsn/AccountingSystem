package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.*;

public class JournalController {

    @FXML private TableView<Transaction> tblJournal;

    @FXML private TableColumn<Transaction, String> colDate;
    @FXML private TableColumn<Transaction, String> colDescription;
    @FXML private TableColumn<Transaction, String> colDebitAccount;
    @FXML private TableColumn<Transaction, Number> colDebitAmount;
    @FXML private TableColumn<Transaction, String> colCreditAccount;
    @FXML private TableColumn<Transaction, Number> colCreditAmount;

    @FXML
    public void initialize() {

        colDate.setCellValueFactory(data -> data.getValue().dateProperty());
        colDescription.setCellValueFactory(data -> data.getValue().descriptionProperty());

        colDebitAccount.setCellValueFactory(data -> data.getValue().getDebitNameProperty());
        colCreditAccount.setCellValueFactory(data -> data.getValue().getCreditNameProperty());

        colDebitAmount.setCellValueFactory(data ->
                data.getValue().getDebit() != null ?
                        data.getValue().amountProperty() : null
        );

        colCreditAmount.setCellValueFactory(data ->
                data.getValue().getCredit() != null ?
                        data.getValue().amountProperty() : null
        );

        tblJournal.setItems(Ledger.getEntries());
    }
}
