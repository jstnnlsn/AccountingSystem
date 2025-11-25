package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.scene.control.*;
import javafx.util.Callback;
import models.*;


public class JournalController {

    @FXML private TableView<Transaction> tblJournal;

    @FXML private TableColumn<Transaction, String> colDate;
    @FXML private TableColumn<Transaction, String> colDescription;
    @FXML private TableColumn<Transaction, String> colDebitAccount;
    @FXML private TableColumn<Transaction, Number> colDebitAmount;
    @FXML private TableColumn<Transaction, String> colCreditAccount;
    @FXML private TableColumn<Transaction, Number> colCreditAmount;

    @FXML private TableColumn<Transaction, Void> colEdit;
    @FXML private TableColumn<Transaction, Void> colDelete;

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

        addEditButton();
        addDeleteButton();
    }

    // ------------------------------------------------------
    // ADD EDIT BUTTON
    // ------------------------------------------------------
    private void addEditButton() {
        Callback<TableColumn<Transaction, Void>, TableCell<Transaction, Void>> factory =
                new Callback<>() {
                    @Override
                    public TableCell<Transaction, Void> call(TableColumn<Transaction, Void> param) {
                        return new TableCell<>() {
                            private final Button btn = new Button("Edit");

                            {
                                btn.setStyle("-fx-background-color: #6fa8dc; -fx-text-fill: white;");
                                btn.setOnAction(e -> {
                                    Transaction t = getTableView().getItems().get(getIndex());
                                    editTransaction(t);
                                });
                            }

                            @Override
                            protected void updateItem(Void item, boolean empty) {
                                super.updateItem(item, empty);
                                if (empty) setGraphic(null);
                                else setGraphic(btn);
                            }
                        };
                    }
                };

        colEdit.setCellFactory(factory);
    }

    // ------------------------------------------------------
    // EDIT TRANSACTION
    // ------------------------------------------------------
    private void editTransaction(Transaction t) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/EditTransaction.fxml"));
            Parent root = loader.load();

            EditTransactionController controller = loader.getController();
            controller.setTransaction(t);

            Stage stage = new Stage();
            stage.setTitle("Edit Transaction");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to open edit window.\n" + e.getMessage()).show();
        }
    }


    // ------------------------------------------------------
    // ADD DELETE BUTTON
    // ------------------------------------------------------
    private void addDeleteButton() {
        Callback<TableColumn<Transaction, Void>, TableCell<Transaction, Void>> factory =
                new Callback<>() {
                    @Override
                    public TableCell<Transaction, Void> call(TableColumn<Transaction, Void> param) {
                        return new TableCell<>() {
                            private final Button btn = new Button("Delete");

                            {
                                btn.setStyle("-fx-background-color: #e06666; -fx-text-fill: white;");
                                btn.setOnAction(e -> {
                                    Transaction t = getTableView().getItems().get(getIndex());
                                    deleteTransaction(t);
                                });
                            }

                            @Override
                            protected void updateItem(Void item, boolean empty) {
                                super.updateItem(item, empty);
                                if (empty) setGraphic(null);
                                else setGraphic(btn);
                            }
                        };
                    }
                };

        colDelete.setCellFactory(factory);
    }

    // ------------------------------------------------------
    // DELETE TRANSACTION (FULLY WORKING)
    // ------------------------------------------------------
    private void deleteTransaction(Transaction t) {

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Transaction");
        confirm.setHeaderText("Are you sure?");
        confirm.setContentText("This will remove the transaction:\n" + t.getDescription());

        if (confirm.showAndWait().get() != ButtonType.OK)
            return;

        if (t.getDebit() != null)
            t.getDebit().setBalance(t.getDebit().getBalance() - t.getAmount());

        if (t.getCredit() != null)
            t.getCredit().setBalance(t.getCredit().getBalance() + t.getAmount());

        Ledger.removeEntry(t);

        AccountManager.triggerUpdate();
        tblJournal.refresh();
    }

}
