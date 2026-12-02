package BankingSystem;

import java.io.IOException;
import java.time.LocalDate;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;

public class SavingsAccController {

   private CustomerStorage customerStorage;

   @FXML private TextField SavingsAmountTextField;
   @FXML private TextArea resultArea3;

   public void setCustomerStorage(CustomerStorage customerStorage) {
      this.customerStorage = customerStorage;
   }

   @FXML
   private void handleViewSavingsAccBalance(ActionEvent event) {
      SavingsAcc account = getAccount();
      if (account == null) return;
      resultArea3.setText("Available balance: BWP " + account.getBalance());
   }

   @FXML
   private void handleViewSavingsAccAccountReport(ActionEvent event) {
      SavingsAcc account = getAccount();
      if (account == null) return;
      resultArea3.setText(account.toString()
         + "\n\nLast withdrawal: " + account.getLastWithdralDate()
         + "\nNext eligible withdrawal: " + account.getNextWithrawalDate()
         + "\nLast interest credited: " + account.getInterestLastCredited()
         + "\nTotal interest credited: BWP " + account.getAccumulatedInterest());
   }

   @FXML
   private void handleViewSavingsAccTransactionHistory(ActionEvent event) {
      SavingsAcc account = getAccount();
      if (account == null) {
         return;
      }
      if (account.getTransactionHistory().isEmpty()) {
         resultArea3.setText("No transactions have been recorded yet.");
      } else {
         resultArea3.setText(account.getTransactionHistory().toString());
      }
   }

   @FXML
   private void handleDepositSavingsAcc(ActionEvent event) {
      SavingsAcc account = getAccount();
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
   private void handleWithdrawSavingsAcc(ActionEvent event) {
      SavingsAcc account = getAccount();
      if (account == null) {
         return;
      }
      Double amount = readAmount();
      if (amount == null) {
         return;
      }
      if (LocalDate.now().isBefore(account.getNextWithrawalDate())) {
         showMessage("You can next withdraw from this account on " + account.getNextWithrawalDate() + ".");
         return;
      }
      if (amount > account.getBalance()) {
         showMessage("Insufficient funds.");
         return;
      }
      int previousCount = account.getTransactionHistory().size();
      account.withdraw(amount);
      showTransactionResult(account, previousCount, "Withdrawal");
   }

   @FXML
   private void handleSavingsAccMonthlyInterest(ActionEvent event) {
      SavingsAcc account = getAccount();
      if (account == null) {
         return;
      }
      account.calculateMonthlyInterest();
      resultArea3.setText("Interest calculation requested. The account model prevents more than one calculation per day; check the application console for any validation message.");
   }

   @FXML
   private void handleSavingsAccCreditInterest(ActionEvent event) {
      SavingsAcc account = getAccount();
      if (account == null) {
         return;
      }
      LocalDate eligibleDate = account.getInterestLastCredited().plusMonths(1);
      if (LocalDate.now().isBefore(eligibleDate)) {
         showMessage("Interest can next be credited on or after " + eligibleDate + ".");
         return;
      }
      double previousBalance = account.getBalance();
      account.creditInterest();
      resultArea3.setText("Interest credit request completed.\nBalance before: BWP " + previousBalance
         + "\nBalance now: BWP " + account.getBalance()
         + "\nTotal interest credited: BWP " + account.getAccumulatedInterest());
   }

   @FXML
   private void handleBackToDashboard(ActionEvent event) {
      returnToDashboard(event);
   }

   private SavingsAcc getAccount() {
      if (customerStorage == null || customerStorage.getCurrentCustomer() == null) {
         showMessage("No customer is currently logged in.");
         return null;
      }
      SavingsAcc account = customerStorage.getCurrentCustomer().getSavingsAcc();
      if (account == null) showMessage("This customer does not have a savings account.");
      return account;
   }

   private Double readAmount() {
      try {
         double amount = Double.parseDouble(SavingsAmountTextField.getText().trim());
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

   private void showTransactionResult(SavingsAcc account, int previousCount, String action) {
      if (account.getTransactionHistory().size() > previousCount) {
         resultArea3.setText(action + " successful.\nNew balance: BWP " + account.getBalance());
         SavingsAmountTextField.clear();
      } else {
         resultArea3.setText(action + " was not completed. Check the application console for the account's validation message.");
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
