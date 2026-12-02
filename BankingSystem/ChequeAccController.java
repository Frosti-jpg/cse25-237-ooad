package BankingSystem;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;

public class ChequeAccController {

   private CustomerStorage customerStorage;

   @FXML private TextField ChequeAccNumberTextField;
   @FXML private TextField ChequeAccAmountTextField;
   @FXML private TextField ChequeAccMonthlyLimitTextField;
   @FXML private TextArea resultArea2;

   public void setCustomerStorage(CustomerStorage customerStorage) {
      this.customerStorage = customerStorage;
   }

   @FXML
   private void handleChequeAccViewBalanace(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) {
         return;
      }
      resultArea2.setText("Available balance: BWP " + account.getBalance());
   }

   @FXML
   private void handleViewChequeAccReport(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) {
         return;
      }
      resultArea2.setText(account.toString() + "\n\nMonthly transaction limit: BWP " + account.getTransactionLimit() + "\nMonthly transaction total: BWP " + account.getMonthlyTransactionSum());
   }

   @FXML
   private void handleChequeAccTransactionHistory(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) {
         return;
      } else if (account.getTransactionHistory().isEmpty()) {
         resultArea2.setText("No transactions have been recorded yet.");
      } else {
         resultArea2.setText(account.getTransactionHistory().toString());
      }
   }

   @FXML
   private void handleChequeAccDeposit(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) {
         return;
      }
      Double amount = readAmount();
      if (amount == null) {
         return;
      }
      int previousCount = account.getTransactionHistory().size();
      account.deposit(amount);
      showTransactionResult(account, previousCount, "Deposit");
   }

   @FXML
   private void handleChequeAccButton(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) {
         return;
      }
      Double amount = readAmount();
      if (amount == null) {
         return;
      }
      int previousCount = account.getTransactionHistory().size();
      account.withdraw(amount);
      showTransactionResult(account, previousCount, "Withdrawal");
   }

   @FXML
   private void handleChequeAccTransfer(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) {
         return;
      }
      Double amount = readAmount();
      if (amount == null) {
         return;
      }
      String recipientNumber = ChequeAccNumberTextField.getText().trim();
      if (recipientNumber.isEmpty()) {
         showMessage("Enter the recipient's cheque account number.");
         return;
      }

      Individual recipient = findRecipient(recipientNumber);
      if (recipient == null) {
         showMessage("No individual with that cheque account number was found.");
         return;
      }

      int previousCount = account.getTransactionHistory().size();
      account.Transfer(amount, recipient);
      showTransactionResult(account, previousCount, "Transfer");
   }

   @FXML
   private void handleUpdateChequeAccMonthlyLimit(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) return;
      double newLimit;
      try {
         newLimit = Double.parseDouble(ChequeAccMonthlyLimitTextField.getText().trim());
      } catch (NumberFormatException e) {
         showMessage("Enter a valid monthly limit.");
         return;
      }
      if (newLimit <= 0 || newLimit < account.getMonthlyTransactionSum()) {
         showMessage("The limit must be positive and cannot be lower than the amount already transacted this month.");
         return;
      }
      account.setTransactionLimit(newLimit);
      resultArea2.setText("Monthly transaction limit updated to BWP " + newLimit);
   }

   @FXML
   private void handleCheckLimitChequeAcc(ActionEvent event) {
      ChequeAcc account = getAccount();
      if (account == null) return;
      double remaining = account.getTransactionLimit() - account.getMonthlyTransactionSum();
      resultArea2.setText("Monthly limit: BWP " + account.getTransactionLimit()
                        + "\nUsed this month: BWP " + account.getMonthlyTransactionSum()
                        + "\nRemaining: BWP " + Math.max(0, remaining))
      ;
   }

   @FXML
   private void handleBackToDashboard(ActionEvent event) {
      returnToDashboard(event);
   }

   private ChequeAcc getAccount() {
      if (customerStorage == null || !(customerStorage.getCurrentCustomer() instanceof Individual)) {
         showMessage("No individual customer is currently logged in.");
         return null;
      }
      ChequeAcc account = ((Individual) customerStorage.getCurrentCustomer()).getChequeAcc();
      if (account == null) showMessage("This customer does not have a cheque account.");
      return account;
   }

   private Double readAmount() {
      try {
         double amount = Double.parseDouble(ChequeAccAmountTextField.getText().trim());
         if (amount <= 0) {
            showMessage("Enter an amount greater than zero.");
            return null;
         }
         return amount;
      } catch (NumberFormatException e) {
         showMessage("Enter a valid transaction amount.");
         return null;
      }
   }

   private Individual findRecipient(String accountNumber) {
      if (customerStorage == null) return null;
      int counter = 0;
      while (counter < customerStorage.getIndividuals().size()) {
         Individual individual = customerStorage.getIndividuals().get(counter);
         if (individual.getChequeAcc() != null
             && accountNumber.equals(individual.getChequeAcc().getaccountNo())) {
            return individual;
         }
         counter++;
      }
      return null;
   }

   private void showTransactionResult(ChequeAcc account, int previousCount, String action) {
      if (account.getTransactionHistory().size() > previousCount) {
         resultArea2.setText(action + " successful.\nNew balance: BWP " + account.getBalance());
         ChequeAccAmountTextField.clear();
      } else {
         resultArea2.setText(action + " was not completed. Check the application console for the account's validation message.");
      }
   }

   private void returnToDashboard(ActionEvent event) {
      try {
         FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
         Parent root = loader.load();
         DashboardController controller = loader.getController();
         controller.setCustomerStorage(customerStorage);
         ((Node) event.getSource()).getScene().setRoot(root);
      } catch (IOException e) {
         showMessage("Unable to return to the dashboard.");
         e.printStackTrace();
      }
   }

   private void showMessage(String message) {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setContentText(message);
      alert.showAndWait();
   }
}
