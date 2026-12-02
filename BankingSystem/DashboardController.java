package BankingSystem;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class DashboardController {

   private CustomerStorage customerStorage;

   @FXML private TextArea resultArea;
   @FXML private TextField InvestmentAccAmountTextField;


   //Setter to receive CustomerStorage
   public void setCustomerStorage(CustomerStorage customerStorage) {
      this.customerStorage = customerStorage;
      //FOR TESTING, REMOVE WITH ADMIN
      if (resultArea != null && customerStorage.getCurrentCustomer() == null) {
         resultArea.setText("Administrator session. No customer is currently selected.");
      }
   }

   @FXML
   private void handleViewCustomerDetails(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (currentCustomer == null) {
         showMessage("Temp Admin.");
         return;
      }
      resultArea.setText(currentCustomer.getCustomerDetails());
   }

   @FXML
   private void handleEditCustomerDetails(ActionEvent event) {
      showMessage("Work in progress.");
   }

   @FXML
   private void handleChequeAcc(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (!(currentCustomer instanceof Individual)) {
         showMessage("A cheque account is only available to individual customers.");
         return;
      }
      if (((Individual) currentCustomer).getChequeAcc() == null) {
         showMessage("You do not have a cheque account yet.");
         return;
      }
      navigateToAccount("ChequeAccount.fxml", event);
   }

   @FXML
   private void handleSavingsAcc(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (currentCustomer == null || currentCustomer.getSavingsAcc() == null) {
         showMessage("You do not have a savings account yet.");
         return;
      }
      navigateToAccount("SavingsAccount.fxml", event);
   }

   @FXML
   private void handleInvestmentAcc(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (currentCustomer == null || currentCustomer.getInvestmentAcc() == null) {
         showMessage("You do not have an investment account yet.");
         return;
      }
      navigateToAccount("InvestmentAccount.fxml", event);
   }

   //opening cheque acc
   @FXML
   private void handleOpenChequeAcc(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (!(currentCustomer instanceof Individual)) {  //checks if the currently logged in customer is an individual customer.
         showMessage("A cheque account can not be opened by a company.");
         return;
      }

      Individual individual = (Individual) currentCustomer;
      if (individual.getEmployment() == null) {
         showMessage("You must be employed before you can open a cheque account.");
         return;
      }
      if (individual.getChequeAcc() != null) {
         showMessage("Cheque account already exists.");
         return;
      }

      String accountNo = requestText("Open Cheque Account", "Enter the new account number:");
      if (accountNo == null || accountNo.trim().isEmpty()) {
         return;
      }
      String branch = requestText("Open Cheque Account", "Enter the branch:");
      if (branch == null || branch.trim().isEmpty()) {
         return;
      }

      individual.openChequeAcc(accountNo.trim(), branch.trim());
      if (individual.getChequeAcc() != null) {
         resultArea.setText("Cheque account opened successfully.\n" + individual.getChequeAcc());
      } else {
         showMessage("The cheque account could not be opened.");
      }
   }

   @FXML
   private void handleOpenSavingsAcc(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (currentCustomer == null) {
         showMessage("The temporary Admin login cannot open a customer account.");
         return;
      }
      if (currentCustomer.getSavingsAcc() != null) {
         showMessage("A savings account already exists for this customer.");
         return;
      }

      String accountNo = requestText("Open Savings Account", "Enter the new account number:");
      if (accountNo == null || accountNo.trim().isEmpty()) {
         return;
      }
      String branch = requestText("Open Savings Account", "Enter the branch:");
      if (branch == null || branch.trim().isEmpty()) {
         return;
      }

      currentCustomer.openSavingsAcc(accountNo.trim(), branch.trim());
      if (currentCustomer.getSavingsAcc() != null) {
         resultArea.setText("Savings account opened successfully.\n" + currentCustomer.getSavingsAcc());
      } else {
         showMessage("The savings account could not be opened.");
      }
   }

   @FXML
   private void handleOpenInvestmentAcc(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (currentCustomer == null) {
         showMessage("The temporary Admin login cannot open a customer account.");
         return;
      }
      if (currentCustomer.getInvestmentAcc() != null) {
         showMessage("An investment account already exists for this customer.");
         return;
      }

      double initialDeposit;
      try {
         initialDeposit = Double.parseDouble(getInvestmentAccAmount());
      } catch (NumberFormatException e) {
         showMessage("Enter a valid initial deposit amount.");
         return;
      }
      if (initialDeposit < 500.00) {
         showMessage("An investment account requires an initial deposit of at least BWP500.");
         return;
      }

      String accountNo = requestText("Open Investment Account", "Enter the new account number:");
      if (accountNo == null || accountNo.trim().isEmpty()) {
         return;
      }
      String branch = requestText("Open Investment Account", "Enter the branch:");
      if (branch == null || branch.trim().isEmpty()) {
         return;
      }

      currentCustomer.openInvestmentAcc(accountNo.trim(), branch.trim(), initialDeposit);
      if (currentCustomer.getInvestmentAcc() != null) {
         //Handles depositing of money to investment tyhe first time.
         currentCustomer.getInvestmentAcc().deposit(initialDeposit);
         resultArea.setText("Investment account opened successfully.\n" + currentCustomer.getInvestmentAcc());
         resultArea.appendText("\nInitial deposit: BWP " + initialDeposit);
      } else {
         showMessage("The investment account could not be opened.");
      }
   }

   //View all transactions
   @FXML
   private void handleViewAllTransactionHistory(ActionEvent event) {
      Customer currentCustomer = getCurrentCustomer();
      if (currentCustomer == null) {
         showMessage("Admin Mode.");
         return;
      }

      StringBuilder transactHistory = new StringBuilder();
      if (currentCustomer instanceof Individual) {
         Individual individual = (Individual) currentCustomer;
         if (individual.getChequeAcc() != null) {
            transactHistory.append("CHEQUE ACCOUNT\n").append(individual.getChequeAcc().getTransactionHistory()).append("\n\n");
         }
      }
      if (currentCustomer.getSavingsAcc() != null) {
         transactHistory.append("SAVINGS ACCOUNT\n").append(currentCustomer.getSavingsAcc().getTransactionHistory()).append("\n\n");
      }
      if (currentCustomer.getInvestmentAcc() != null) {
         transactHistory.append("INVESTMENT ACCOUNT\n").append(currentCustomer.getInvestmentAcc().getTransactionHistory()).append("\n\n");
      }

      if (transactHistory.length() == 0) {
         resultArea.setText("No accounts or transactions have been made yet.");
      } else {
         resultArea.setText(transactHistory.toString());
      }
   }

   //Implement log out button
   @FXML
   private void handleLogout(ActionEvent event) {
      if (customerStorage != null) {
         customerStorage.setCurrentCustomer(null);
      }
      try {
         FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginView.fxml"));
         Parent root = loader.load();
         LoginController controller = loader.getController();
         Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
         controller.setPrimaryStage(stage);
         controller.setCustomerStorage(customerStorage);
         stage.getScene().setRoot(root);
      } catch (IOException e) {
         showMessage("Unable to return to the login page.");
         e.printStackTrace();
      }
   }

   private void navigateToAccount(String fxmlFile, ActionEvent event) {
      try {
         FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
         Parent root = loader.load();
         Object controller = loader.getController();

         if (controller instanceof ChequeAccController) {
            ((ChequeAccController) controller).setCustomerStorage(customerStorage);
         } else if (controller instanceof SavingsAccController) {
            ((SavingsAccController) controller).setCustomerStorage(customerStorage);
         } else if (controller instanceof InvestmentAccController) {
            ((InvestmentAccController) controller).setCustomerStorage(customerStorage);
         }

         ((Node) event.getSource()).getScene().setRoot(root);
      } catch (IOException e) {
         showMessage("Unable to open the selected account page.");
         e.printStackTrace();
      }
   }

   private Customer getCurrentCustomer() {
      if (customerStorage == null) return null;
      return customerStorage.getCurrentCustomer();
   }

   private String requestText(String title, String prompt) {
      TextInputDialog dialog = new TextInputDialog();
      dialog.setTitle(title);
      dialog.setHeaderText(null);
      dialog.setContentText(prompt);
      return dialog.showAndWait().orElse(null);
   }

   private String getInvestmentAccAmount() {
      //The dashboard FXML has one amount field for the investment account's opening deposit.
      if (InvestmentAccAmountTextField == null) {
         return "";
      } else {
         return InvestmentAccAmountTextField.getText().trim();
      }
   }   //hide this field or throw an error when a company tries using it


   private void showMessage(String message) {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setContentText(message);
      alert.showAndWait();
   }
}
