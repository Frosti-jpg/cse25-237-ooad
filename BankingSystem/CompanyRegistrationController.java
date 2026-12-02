package BankingSystem;

import java.util.ArrayList;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;

public class CompanyRegistrationController {

   private CustomerStorage customerStorage;

   private String companyID;
   private String companyName;
   private String companyType;
   private String companyPhysicalAddress;
   private String companyTelephone;
   private double companyYearlyTurnover;

   private Shareholder currentShareholder;
   private final ArrayList<Shareholder> temporaryShareholders = new ArrayList<>();

   @FXML private AnchorPane CompanyInformationTab;
   @FXML private AnchorPane CompanyShareholderPage;
   @FXML private AnchorPane CompanyShareholderNextOfKinTab;
   @FXML private AnchorPane CompanyAddShareholderTab;
   @FXML private AnchorPane CompanyPasswordRegistrationPage;

   @FXML private TextField CompanyUIDTextField;
   @FXML private TextField CompanyNameTextField;
   @FXML private TextField CompanyTypeTextField;
   @FXML private TextField CompanyPhysicalAddressTextField;
   @FXML private TextField CompanyTelephoneTextField;
   @FXML private TextField CompanyYearlyTurnoverTextField;

   @FXML private TextField CompanyShareholderIDTextField;
   @FXML private TextField CompanyShareholderForenamesTextField;
   @FXML private TextField CompanyShareholderLastnameTextField;
   @FXML private DatePicker CompanyShareholderDateOfBirthField;
   @FXML private TextField CompanyShareholderPlaceOfBirthTextField;
   @FXML private TextField CompanyShareholderNationalityTextField;
   @FXML private RadioButton CompanyShareholderMaleRadio;
   @FXML private RadioButton CompanyShareholderFemaleRadio;
   @FXML private TextField CompanyShareholderEyeColourTextField;
   @FXML private TextField CompanyShareholderPhoneNumberTextField;
   @FXML private TextField CompanyShareholderPostalAddressTextField;
   @FXML private TextField CompanyShareholderHomeAddressTextField;

   @FXML private TextField CompanyShareholderNextOfKinIDTextField;
   @FXML private TextField CompanyShareholderNextOfKinForenamesTextField;
   @FXML private TextField CompanyShareholderNextOfKinLastnameTextField;
   @FXML private DatePicker CompanyShareholderNextOfKinDateOfBirthField;
   @FXML private RadioButton CompanyShareholderNextOfKinMaleRadio;
   @FXML private RadioButton CompanyShareholderNextOfKinFemaleRadio;
   @FXML private TextField CompanyShareholderNextOfKinPhoneNumberTextField;
   @FXML private TextField CompanyShareholderNextOfKinPostalAddressTextField;
   @FXML private TextField CompanyShareholderNextOfKinHomeAddressTextField;
   @FXML private TextField CompanyShareholderNextOfKinRelationshipTextField;

   @FXML private PasswordField CompanyPasswordTextField;
   @FXML private PasswordField CompanyPasswordConfirmationTextField;

   public void setCustomerStorage(CustomerStorage customerStorage) {
      this.customerStorage = customerStorage;
   }

   @FXML
   private void handleCompanyInfoNext(ActionEvent event) {
      if (CompanyUIDTextField.getText().trim().isEmpty() || CompanyNameTextField.getText().trim().isEmpty() || CompanyTypeTextField.getText().trim().isEmpty() || CompanyPhysicalAddressTextField.getText().trim().isEmpty() || CompanyTelephoneTextField.getText().trim().isEmpty() || CompanyYearlyTurnoverTextField.getText().trim().isEmpty()) {
         showMessage("Please complete all company details.");
         return;
      }

      try {
         int tempCompanyTelephone = Integer.parseInt(CompanyTelephoneTextField.getText().trim());
         double tempCompanyYearlyTurnover = Double.parseDouble(CompanyYearlyTurnoverTextField.getText().trim());
      } catch (NumberFormatException e) {
         showMessage("Company telephone and yearly turnover must be valid numbers.");
         return;
      }
      if (companyYearlyTurnover < 0) {
         showMessage("Yearly turnover cannot be negative.");
         return;
      }

      companyID = CompanyUIDTextField.getText().trim();
      companyName = CompanyNameTextField.getText().trim();
      companyType = CompanyTypeTextField.getText().trim();
      companyPhysicalAddress = CompanyPhysicalAddressTextField.getText().trim();
      companyTelephone = CompanyTelephoneTextField.getText().trim();
      companyYearlyTurnover = Double.parseDouble(CompanyYearlyTurnoverTextField.getText().trim());

      CompanyInformationTab.setVisible(false);
      CompanyShareholderPage.setVisible(true);
   }

   @FXML
   private void handleCompanyAddShareholder(ActionEvent event) {
      CompanyAddShareholderTab.setVisible(false);
      CompanyShareholderPage.setVisible(true);
   }

   @FXML
   private void handleCompanyNoAddShareholder(ActionEvent event) {
      CompanyAddShareholderTab.setVisible(false);
      CompanyPasswordRegistrationPage.setVisible(true);
   }

   @FXML
   private void handleCompanyShareholderNext(ActionEvent event) {
      if (CompanyShareholderIDTextField.getText().trim().isEmpty() || CompanyShareholderForenamesTextField.getText().trim().isEmpty() || CompanyShareholderLastnameTextField.getText().trim().isEmpty() || CompanyShareholderDateOfBirthField.getValue() == null || CompanyShareholderPlaceOfBirthTextField.getText().trim().isEmpty() || CompanyShareholderNationalityTextField.getText().trim().isEmpty() || CompanyShareholderEyeColourTextField.getText().trim().isEmpty() || CompanyShareholderPhoneNumberTextField.getText().trim().isEmpty() || CompanyShareholderPostalAddressTextField.getText().trim().isEmpty() || CompanyShareholderHomeAddressTextField.getText().trim().isEmpty()) {
         showMessage("Please complete all shareholder details.");
         return;
      }
      if (!CompanyShareholderMaleRadio.isSelected() && !CompanyShareholderFemaleRadio.isSelected()) {
         showMessage("Please select the shareholder's gender.");
         return;
      }

      int tempShareholderID;
      int tempShareholderPhone;
      try {
         tempShareholderID = Integer.parseInt(CompanyShareholderIDTextField.getText().trim());
         tempShareholderPhone = Integer.parseInt(CompanyShareholderPhoneNumberTextField.getText().trim());
      } catch (NumberFormatException e) {
         showMessage("Shareholder ID and phone number must contain numbers only.");
         return;
      }
      
      char shareholderGender;
      if (CompanyShareholderMaleRadio.isSelected()) {
         shareholderGender = 'M';
      } else {
         shareholderGender = 'F';
      }

      currentShareholder = new Shareholder(CompanyShareholderIDTextField.getText().trim(), CompanyShareholderForenamesTextField.getText().trim(), CompanyShareholderLastnameTextField.getText().trim(), CompanyShareholderDateOfBirthField.getValue(), CompanyShareholderPlaceOfBirthTextField.getText().trim(), CompanyShareholderNationalityTextField.getText().trim(), shareholderGender, CompanyShareholderEyeColourTextField.getText().trim(), CompanyShareholderPhoneNumberTextField.getText().trim(), CompanyShareholderPostalAddressTextField.getText().trim(), CompanyShareholderHomeAddressTextField.getText().trim(), null);

      CompanyShareholderPage.setVisible(false);
      CompanyShareholderNextOfKinTab.setVisible(true);
   }

   @FXML
   private void handleCompanyNextOfKinConfirm(ActionEvent event) {
      if (currentShareholder == null) {
         showMessage("Please enter the shareholder's details first.");
         return;
      }
      if (CompanyShareholderNextOfKinIDTextField.getText().trim().isEmpty() || CompanyShareholderNextOfKinForenamesTextField.getText().trim().isEmpty() || CompanyShareholderNextOfKinLastnameTextField.getText().trim().isEmpty() || CompanyShareholderNextOfKinDateOfBirthField.getValue() == null || CompanyShareholderNextOfKinPhoneNumberTextField.getText().trim().isEmpty() || CompanyShareholderNextOfKinPostalAddressTextField.getText().trim().isEmpty() || CompanyShareholderNextOfKinHomeAddressTextField.getText().trim().isEmpty() || CompanyShareholderNextOfKinRelationshipTextField.getText().trim().isEmpty()) {
         showMessage("Please complete all Next of Kin details.");
         return;
      }
      if (!CompanyShareholderNextOfKinMaleRadio.isSelected() && !CompanyShareholderNextOfKinFemaleRadio.isSelected()) {
         showMessage("Please select the Next of Kin's gender.");
         return;
      }

      int tempNextOfKinID;
      int tempNextOfKinPhone;
      try {
         tempNextOfKinID = Integer.parseInt(CompanyShareholderNextOfKinIDTextField.getText().trim());
         tempNextOfKinPhone = Integer.parseInt(CompanyShareholderNextOfKinPhoneNumberTextField.getText().trim());
      } catch (NumberFormatException e) {
         showMessage("Next of Kin ID and phone number must contain numbers only.");
         return;
      }
      
      char shareholderNextOfKinGender;
      if (CompanyShareholderNextOfKinMaleRadio.isSelected()) {
         shareholderNextOfKinGender = 'M';
      } else {
         shareholderNextOfKinGender = 'F';
      }

      currentShareholder.addNextOfKin(CompanyShareholderNextOfKinIDTextField.getText().trim(), CompanyShareholderNextOfKinForenamesTextField.getText().trim(), CompanyShareholderNextOfKinLastnameTextField.getText().trim(), CompanyShareholderNextOfKinDateOfBirthField.getValue(), shareholderNextOfKinGender, CompanyShareholderNextOfKinPhoneNumberTextField.getText().trim(), CompanyShareholderNextOfKinPostalAddressTextField.getText().trim(), CompanyShareholderNextOfKinHomeAddressTextField.getText().trim(), CompanyShareholderNextOfKinRelationshipTextField.getText().trim());
      clearNextOfKinFields();
      showMessage("Next of Kin details saved. You can add another or continue.");
      return;
   }

   @FXML
   private void handleCompanyShareholderNextOfKinNext(ActionEvent event) {
      if (currentShareholder == null || currentShareholder.getNextOfKin().isEmpty()) {
         showMessage("Please add at least one Next of Kin for this shareholder.");
         return;
      }
      temporaryShareholders.add(currentShareholder);
      currentShareholder = null;
      clearShareholderFields();
      CompanyShareholderNextOfKinTab.setVisible(false);
      CompanyAddShareholderTab.setVisible(true);
   }

   @FXML
   private void handleCompanyPasswordRegistration(ActionEvent event) {
      String password = CompanyPasswordTextField.getText();
      String confirmation = CompanyPasswordConfirmationTextField.getText();

      if (password.isEmpty() || confirmation.isEmpty()) {
         showMessage("Please enter and confirm the company password.");
         return;
      }
      if (!password.equals(confirmation)) {
         showMessage("The passwords do not match.");
         return;
      }
      if (customerStorage == null) {
         showMessage("Customer storage has not been connected.");
         return;
      }

      int counter = 0;
      while (counter < customerStorage.getCompanies().size()) {
         if (companyID.equals(customerStorage.getCompanies().get(counter).getCompanyId())) {
            showMessage("A company with this registration ID already exists.");
            return;
         }
         counter++;
      }

      Company newCompany = new Company();
      newCompany.setCompanyId(companyID);
      newCompany.setCompanyName(companyName);
      newCompany.setCompanyType(companyType);
      newCompany.setCompanyPhysicalAddress(companyPhysicalAddress);
      newCompany.setCompanyTelephone(companyTelephone);
      newCompany.setYearlyTurnover(companyYearlyTurnover);
      newCompany.setPassword(password);

      counter = 0;
      while (counter < temporaryShareholders.size()) {
         Shareholder shareholder = temporaryShareholders.get(counter);
         shareholder.setCompany(newCompany);
         newCompany.getShareholder().add(shareholder);
         counter++;
      }

      customerStorage.getCompanies().add(newCompany);
      showMessage("Company registration completed successfully.");
      clearRegistrationForm();
      navigateToLogin(event);
   }

   @FXML
   private void handleCompanyInfoCancel(ActionEvent event) {
      clearRegistrationForm();
      navigateToLogin(event);
   }

   private void clearNextOfKinFields() {
      CompanyShareholderNextOfKinIDTextField.clear();
      CompanyShareholderNextOfKinForenamesTextField.clear();
      CompanyShareholderNextOfKinLastnameTextField.clear();
      CompanyShareholderNextOfKinDateOfBirthField.setValue(null);
      CompanyShareholderNextOfKinMaleRadio.getToggleGroup().selectToggle(null);
      CompanyShareholderNextOfKinPhoneNumberTextField.clear();
      CompanyShareholderNextOfKinPostalAddressTextField.clear();
      CompanyShareholderNextOfKinHomeAddressTextField.clear();
      CompanyShareholderNextOfKinRelationshipTextField.clear();
   }

   private void clearShareholderFields() {
      CompanyShareholderIDTextField.clear();
      CompanyShareholderForenamesTextField.clear();
      CompanyShareholderLastnameTextField.clear();
      CompanyShareholderDateOfBirthField.setValue(null);
      CompanyShareholderPlaceOfBirthTextField.clear();
      CompanyShareholderNationalityTextField.clear();
      CompanyShareholderMaleRadio.getToggleGroup().selectToggle(null);
      CompanyShareholderEyeColourTextField.clear();
      CompanyShareholderPhoneNumberTextField.clear();
      CompanyShareholderPostalAddressTextField.clear();
      CompanyShareholderHomeAddressTextField.clear();
   }

   private void clearRegistrationForm() {
      CompanyUIDTextField.clear();
      CompanyNameTextField.clear();
      CompanyTypeTextField.clear();
      CompanyPhysicalAddressTextField.clear();
      CompanyTelephoneTextField.clear();
      CompanyYearlyTurnoverTextField.clear();
      clearShareholderFields();
      clearNextOfKinFields();
      CompanyPasswordTextField.clear();
      CompanyPasswordConfirmationTextField.clear();

      companyID = "";
      companyName = "";
      companyType = "";
      companyPhysicalAddress = "";
      companyTelephone = "";
      companyYearlyTurnover = 0;
      currentShareholder = null;
      temporaryShareholders.clear();

      CompanyInformationTab.setVisible(true);
      CompanyShareholderPage.setVisible(false);
      CompanyShareholderNextOfKinTab.setVisible(false);
      CompanyAddShareholderTab.setVisible(false);
      CompanyPasswordRegistrationPage.setVisible(false);
   }
   
   private void navigateToLogin(ActionEvent event) {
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

   private void showMessage(String message) {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setContentText(message);
      alert.showAndWait();
   }
}
