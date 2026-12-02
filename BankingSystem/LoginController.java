package BankingSystem;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class LoginController {

   private Stage primaryStage;
   private CustomerStorage customerStorage;

   //TEMPORYR DONT FORGET TO REMOVE THIS!!!
   private static final String ADMIN_ID = "admin";
   private static final String ADMIN_PASSWORD = "admin123";

   @FXML private TextField LoginIDTextField;
   @FXML private PasswordField LoginPasswordField;

   //setter to get primaryStage
   public void setPrimaryStage(Stage primaryStage) {
      this.primaryStage = primaryStage;
   }

   //setter to get CustomerStorage
   public void setCustomerStorage(CustomerStorage customerStorage) {
      this.customerStorage = customerStorage;
   }

   @FXML
   private void handleLogin(ActionEvent event) {
      String id = LoginIDTextField.getText().trim();
      String password = LoginPasswordField.getText();

      if (id.isEmpty() || password.isEmpty()) {
         showMessage("Please enter your ID and Password.");
         return;
      }
      if (customerStorage == null) {
         showMessage("Customer storage has not been connected.");
         return;
      }

      //AND THAT!!!
      if (ADMIN_ID.equals(id) && ADMIN_PASSWORD.equals(password)) {
         customerStorage.setCurrentCustomer(null);
         navigateToDashboard();
         return;
      }

      //Passes ID and password to the authenticator, then returns the Customer if they exist
      Customer authenticatedCustomer = authenticateCustomer(id, password);

      if (authenticatedCustomer == null) {
         showMessage("Incorrect ID or Password Entered!");
         return;
      }

      customerStorage.setCurrentCustomer(authenticatedCustomer);
      navigateToDashboard();
   }

   //Checks if the entered id and password belong to registered customer
   private Customer authenticateCustomer(String id, String password) {
      int counter = 0;

      //Skimming through Individual customers
      while (counter < customerStorage.getIndividuals().size()) {
         Individual individual = customerStorage.getIndividuals().get(counter);
         if (id.equals(individual.getIdNumber()) && password.equals(individual.getPassword())) {
            return individual;
         }
         counter++;
      }

      counter = 0;
      //Skimming through Company customers
      while (counter < customerStorage.getCompanies().size()) {
         Company company = customerStorage.getCompanies().get(counter);
         if (id.equals(company.getCompanyId()) && password.equals(company.getPassword())) {
            return company;
         }
         counter++;
      }
      //if no customer is found
      return null;
   }

   @FXML
   private void handleIndividualRegistration(ActionEvent event) {  //Individual Customer Registration
      navigateToRegistration("IndividualRegistrationView.fxml");
   }

   @FXML
   private void handleCompanyRegistration(ActionEvent event) {  //Company Customer Registration
      navigateToRegistration("CompanyRegistrationView.fxml");
   }

   private void navigateToRegistration(String fxmlFile) {
      try {
         FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
         Parent root = loader.load();
         Object controller = loader.getController();

         if (controller instanceof IndividualRegistrationController) {
            ((IndividualRegistrationController) controller).setCustomerStorage(customerStorage);
         } else if (controller instanceof CompanyRegistrationController) {
            ((CompanyRegistrationController) controller).setCustomerStorage(customerStorage);
         }

         primaryStage.getScene().setRoot(root);
      } catch (IOException e) {
         showMessage("Page undergoing maintenance.");
         e.printStackTrace();
      }
   }

   private void navigateToDashboard() {
      try {
         FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
         Parent root = loader.load();
         DashboardController controller = loader.getController();
         controller.setCustomerStorage(customerStorage);
         primaryStage.getScene().setRoot(root);
      } catch (IOException e) {
         showMessage("Dashboard is currently unavailable.");
         e.printStackTrace();
      }
   }

   //method helps manage navigation between pages that do not require controller setup
   private void navigateTo(String fxmlFile) {
      try {
         Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
         primaryStage.getScene().setRoot(root);
      } catch (IOException e) {
         showMessage("Page undergoing maintenance.");
         e.printStackTrace();
      }
   }

   private void showMessage(String message) {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setContentText(message);
      alert.showAndWait();
   }
}
