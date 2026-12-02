package BankingSystem;

import java.io.IOException;
import java.time.LocalDate;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;

public class InvestmentAccController {

   private CustomerStorage customerStorage;

   @FXML private TextField InvestmentAccAmontTextField;
   @FXML private TextArea resultArea4;

   public void setCustomerStorage(CustomerStorage customerStorage) {
      this.customerStorage = customerStorage;
   }

   @FXML
   private void handleViewInvestmentAccBalance(ActionEvent event) {
      InvestmentAcc account = getAccount();
      if (account == null) {
         return;
      }
      resultArea4.setText("Available balance: BWP " + account.getBalance());
   }

   @FXML
   private void handleViewInvestmentAccReport(ActionEvent event) {
      InvestmentAcc account = getAccount();
      if (account == null) {
         return;
      }
      String accountDetails = account.toString();
      accountDetails += "\n\nLast withdrawal: " + account.getLastWithdralDate();
      accountDetails += "\nNext eligible withdrawal: " + account.getNextWithrawalDate();
      accountDetails += "\nLast interest credited: " + account.getInterestLastCredited();
      accountDetails += "\nTotal interest credited: BWP " + account.getAccumulatedInterest();
      resultArea4.setText(accountDetails);
   }

   @FXML
   private void handleViewInvestmentAccTransactionHistory(ActionEvent event) {
      InvestmentAcc account = getAccount();
      if (account == null) {
         return;
      }
      if (account.getTransactionHistory().isEmpty()) {
         resultArea4.setText("No transactions have been recorded yet.");
      } else {
         resultArea4.setText(account.getTransactionHistory().toString());
      }
   }

   @FXML
   private void handleInvestmentAccDeposit(ActionEvent event) {
      InvestmentAcc account = getAccount();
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
   private void handleWithdrawInvestmentAcc(ActionEvent event) {
      InvestmentAcc account = getAccount();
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
   private void handleMonthlyInterestInvestmentAcc(ActionEvent event) {
      InvestmentAcc account = getAccount();
      if (account == null) {
         return;
      }
      account.calculateMonthlyInterest();
      resultArea4.setText("Interest calculation requested. You can only do this once a day!");
   }

   @FXML
   private void handleCreditInterestInvestmentAcc(ActionEvent event) {
      InvestmentAcc account = getAccount();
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
      resultArea4.setText("Interest credit request completed.\nBalance before: BWP " + previousBalance
                        + "\nBalance now: BWP " + account.getBalance()
                        + "\nTotal interest credited: BWP " + account.getAccumulatedInterest());
   }

   @FXML
   private void handleBackToDashboard(ActionEvent event) {
      returnToDashboard(event);
   }

   private InvestmentAcc getAccount() {
      if (customerStorage == null || customerStorage.getCurrentCustomer() == null) {
         showMessage("No customer is currently logged in.");
         return null;
      }
      InvestmentAcc account = customerStorage.getCurrentCustomer().getInvestmentAcc();
      
      if (account == null) {
         showMessage("Investment Account has not been created yet.");
      }
      return account;
   }

   private Double readAmount() {
      try {
         double amount = Double.parseDouble(InvestmentAccAmontTextField.getText().trim());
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

   private void showTransactionResult(InvestmentAcc account, int previousCount, String action) {
      if (account.getTransactionHistory().size() > previousCount) {
         resultArea4.setText(action + " successful.\nNew balance: BWP " + account.getBalance());
         InvestmentAccAmontTextField.clear();
      } else {
         resultArea4.setText(action + " was not completed. Contact the bank.");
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
