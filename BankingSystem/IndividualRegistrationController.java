package BankingSystem;

import java.time.LocalDate;
import java.util.ArrayList;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

public class IndividualRegistrationController {

   private CustomerStorage customerStorage;

   public void setCustomerStorage(CustomerStorage customerStorage) {
      this.customerStorage = customerStorage;
   }

   private void showMessage(String message) {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setContentText(message);
      alert.showAndWait();
   }

   //Temporary storage for the details collected across the registration pages
   private String individualID;
   private String individualForenames;
   private String individualLastname;
   private LocalDate individualDateOfBirth;
   private String individualPlaceOfBirth;
   private String individualNationality;
   private char individualGender;
   private String individualEyeColour;
   private String individualPhoneNumber;
   private String individualPostalAddress;
   private String individualHomeAddress;

   private ArrayList<NextOfKin> temporaryNextOfKin = new ArrayList<>();
   private Employment temporaryEmployment;
   private ArrayList<AdditionalIncomeSources> temporaryAdditionalIncomeSources = new ArrayList<>();

   //Individual Registration Pages
   @FXML private AnchorPane IndividualIdentityDetailsTab;
   @FXML private AnchorPane IndividualNextOfKinTab;
   @FXML private AnchorPane IndividualEmpTab;
   @FXML private AnchorPane IndividualPasswordTab;

   //Identity Details
   @FXML public TextField IndividualIDTextField;
   @FXML public TextField IndividualForenamesTextField;
   @FXML public TextField IndividualLastnameTextField;
   @FXML public DatePicker IndividualDateOfBirthField;
   @FXML public TextField IndividualPlaceOfBirthTextField;
   @FXML public TextField IndividualNationalityTextField;
   @FXML public RadioButton IndividualMaleRadio;
   @FXML public RadioButton IndividualFemaleRadio;
   @FXML public TextField IndividualEyeColourTextField;
   @FXML public TextField IndividualPhoneNumberTextField;
   @FXML public TextField IndividualPostalAddressTextField;
   @FXML public TextField IndividualHomeAddressTextField;

   @FXML public Button NextIndividualIdentityDetailsButton;
   @FXML public Button IndividualIdentityDetailsCancelButton;

   //Individual Next Of Kin Details
   @FXML public TextField IndividualNextOfKinIDTextField;
   @FXML public TextField IndividualNextOfKinForenamesTextField;
   @FXML public TextField IndividualNextOfKinLastnameTextField;
   @FXML public DatePicker IndividualNextOfKinDateOfBirthField;
   @FXML public RadioButton IndividualNextOfKinMaleRadio;
   @FXML public RadioButton IndividualNextOfKinFemaleRadio;
   @FXML public TextField IndividualNextOfKinPhoneNumberTextField;
   @FXML public TextField IndividualNextOfKinPostalAddressTextField;
   @FXML public TextField IndividualNextOfKinHomeAddressTextField;
   @FXML public TextField IndividualNextOfKinRelationshipTextField;

   //Employment and additional income details
   @FXML private TextField IndividualEmpCompanyNameTextField;
   @FXML private TextField IndividualEmpCompanyAddressTextField;
   @FXML private TextField IndividualEmpAnnualSalaryTextField;
   @FXML private TextField IndividualEmpPositionTextField;
   @FXML private DatePicker IndividualEmpDateField;
   @FXML private TextField IndividualIncomeSourcesTextField;

   //Password details
   @FXML private PasswordField IndividualPasswordTextField;
   @FXML private PasswordField IndividualPasswordConfirmationTextField;

   //The personal info page
   @FXML
   public void handleIndividualIdentityDetails(ActionEvent event) {  //The next button on the first page will first check that all fields are filled
      if (IndividualIDTextField.getText().trim().isEmpty() || IndividualForenamesTextField.getText().trim().isEmpty() || IndividualLastnameTextField.getText().trim().isEmpty() || IndividualDateOfBirthField.getValue() == null || IndividualPlaceOfBirthTextField.getText().trim().isEmpty() || IndividualNationalityTextField.getText().trim().isEmpty() || IndividualEyeColourTextField.getText().trim().isEmpty() || IndividualPhoneNumberTextField.getText().trim().isEmpty() || IndividualPostalAddressTextField.getText().trim().isEmpty() || IndividualHomeAddressTextField.getText().trim().isEmpty()) {
         showMessage("Please fill in all details.");
         return;
      }
      if (!IndividualMaleRadio.isSelected() && !IndividualFemaleRadio.isSelected()) {  //Then makes sure a gender is selected
         showMessage("Please select a gender.");
         return;
      }

      //Saving all the identity details so they can be used after password is confirmed
      individualID = IndividualIDTextField.getText().trim();
      individualForenames = IndividualForenamesTextField.getText().trim();
      individualLastname = IndividualLastnameTextField.getText().trim();
      individualDateOfBirth = IndividualDateOfBirthField.getValue();
      individualPlaceOfBirth = IndividualPlaceOfBirthTextField.getText().trim();
      individualNationality = IndividualNationalityTextField.getText().trim();      
      individualEyeColour = IndividualEyeColourTextField.getText().trim();
      individualPhoneNumber = IndividualPhoneNumberTextField.getText().trim();
      individualPostalAddress = IndividualPostalAddressTextField.getText().trim();
      individualHomeAddress = IndividualHomeAddressTextField.getText().trim();
            
      if (IndividualMaleRadio.isSelected()) {
         individualGender = 'M';
      } else {
         individualGender = 'F';
      }

      IndividualIdentityDetailsTab.setVisible(false); //Then pages up to Next of Kin stuff!
      IndividualNextOfKinTab.setVisible(true);
   }

   @FXML
   private void handleIndividualCancelIdentityDetails(ActionEvent event) {
      clearRegistrationForm();
      navigateToLogin(event);
   }
   
   
   //The next of kin page
   @FXML
   private void handleNextIndividualNextOfKin(ActionEvent event) {
      if (hasUnconfirmedNextOfKinDetails()) {
         showMessage("Please confirm or clear the current Next of Kin details before proceeding.");
         return;
      }

      if (temporaryNextOfKin.isEmpty()) {
         showMessage("Please add at least one Next of Kin before proceeding.");
         return;
      }

      IndividualNextOfKinTab.setVisible(false);
      IndividualEmpTab.setVisible(true);
   }

   @FXML
   private void handleBackIndividualNextOfKin(ActionEvent event) {
      IndividualNextOfKinTab.setVisible(false);
      IndividualIdentityDetailsTab.setVisible(true);
   }

   @FXML
   private void handleIndividualNextOfKinConfirm(ActionEvent event) {
      if (IndividualNextOfKinIDTextField.getText().trim().isEmpty() || IndividualNextOfKinForenamesTextField.getText().trim().isEmpty() || IndividualNextOfKinLastnameTextField.getText().trim().isEmpty() || IndividualNextOfKinDateOfBirthField.getValue() == null || IndividualNextOfKinPhoneNumberTextField.getText().trim().isEmpty() || IndividualNextOfKinPostalAddressTextField.getText().trim().isEmpty() || IndividualNextOfKinHomeAddressTextField.getText().trim().isEmpty() || IndividualNextOfKinRelationshipTextField.getText().trim().isEmpty()) {
         showMessage("Please fill in all Next of Kin details.");
         return;
      }
      if (!IndividualNextOfKinMaleRadio.isSelected() && !IndividualNextOfKinFemaleRadio.isSelected()) {
         showMessage("Please select the Next of Kin's gender.");
         return;
      }

      int tempNextOfKinID;
      int tempNextOfKinPhoneNumber;
      try {
         tempNextOfKinID = Integer.parseInt(IndividualNextOfKinIDTextField.getText().trim());
         tempNextOfKinPhoneNumber = Integer.parseInt(IndividualNextOfKinPhoneNumberTextField.getText().trim());
      } catch (NumberFormatException e) {
         showMessage("The Next of Kin ID and phone number must contain numbers only.");
         return;
      }

      char nextOfKinGender;
      if (IndividualNextOfKinMaleRadio.isSelected()) {
         nextOfKinGender = 'M';
      } else {
         nextOfKinGender = 'F';
      }
      
      NextOfKin nextOfKin = new NextOfKin(IndividualNextOfKinIDTextField.getText().trim(), IndividualNextOfKinForenamesTextField.getText().trim(), IndividualNextOfKinLastnameTextField.getText().trim(), IndividualNextOfKinDateOfBirthField.getValue(), nextOfKinGender, IndividualNextOfKinPhoneNumberTextField.getText().trim(), IndividualNextOfKinPostalAddressTextField.getText().trim(), IndividualNextOfKinHomeAddressTextField.getText().trim(), IndividualNextOfKinRelationshipTextField.getText().trim());

      temporaryNextOfKin.add(nextOfKin);
      clearNextOfKinFields();
      showMessage("Next of Kin details saved. You can add another or continue.");
   }

   @FXML
   private void handleBackIndividualEmployment(ActionEvent event) {
      IndividualEmpTab.setVisible(false);
      IndividualNextOfKinTab.setVisible(true);
   }

   @FXML
   private void handleBackIndividualPassword(ActionEvent event) {
      IndividualPasswordTab.setVisible(false);
      IndividualEmpTab.setVisible(true);
   }

   @FXML
   private void handleIndividualAIncomeSources(ActionEvent event) {
      String incomeSource = IndividualIncomeSourcesTextField.getText().trim();

      if (incomeSource.isEmpty()) {
         showMessage("Please enter an additional income source first.");
         return;
      }

      temporaryAdditionalIncomeSources.add(new AdditionalIncomeSources(incomeSource));
      IndividualIncomeSourcesTextField.clear();
      showMessage("Additional income source saved.");
   }

   @FXML
   private void handleNextIndividualEmployment(ActionEvent event) {
      if (IndividualEmpCompanyNameTextField.getText().trim().isEmpty() || IndividualEmpCompanyAddressTextField.getText().trim().isEmpty() || IndividualEmpAnnualSalaryTextField.getText().trim().isEmpty() || IndividualEmpPositionTextField.getText().trim().isEmpty() || IndividualEmpDateField.getValue() == null) {
         showMessage("Please enter all the employment details.");
         return;
      }

      if (!IndividualIncomeSourcesTextField.getText().trim().isEmpty()) {
         showMessage("Please confirm or clear the additional income source before continuing.");
         return;
      }
      double annualSalary;
      try {
         annualSalary = Double.parseDouble(IndividualEmpAnnualSalaryTextField.getText().trim());
      } catch (NumberFormatException e) {
         showMessage("Please enter a valid number for annual salary.");
         return;
      }
      if (annualSalary < 0) {
         showMessage("Annual salary cannot be a negative number.");
         return;
      }
      temporaryEmployment = new Employment(IndividualEmpCompanyNameTextField.getText().trim(), IndividualEmpCompanyAddressTextField.getText().trim(), annualSalary, IndividualEmpPositionTextField.getText().trim(), IndividualEmpDateField.getValue());
      IndividualEmpTab.setVisible(false);
      IndividualPasswordTab.setVisible(true);
   }


   @FXML
   private void handleNextIndividualPassword(ActionEvent event) {
      String password = IndividualPasswordTextField.getText();
      String passwordConfirmation = IndividualPasswordConfirmationTextField.getText();

      if (password.isEmpty() || passwordConfirmation.isEmpty()) {
         showMessage("Please enter and confirm your password.");
         return;
      }
      if (!password.equals(passwordConfirmation)) {
         showMessage("The passwords do not match. Please try again.");
         return;
      }
      if (customerStorage == null) {
         showMessage("Customer storage has not been connected.");
         return;
      }
      //Check that this ID has not already been registered
      int counter = 0;
      while (counter < customerStorage.getIndividuals().size()) {
         if (individualID.equals(customerStorage.getIndividuals().get(counter).getIdNumber())) {
            showMessage("An individual with this ID number is already registered.");
            return;
         }
         counter++;
      }

      //Create the Individual object using the details collected from earlier
      Individual newIndividual = new Individual(individualID, individualForenames, individualLastname, individualDateOfBirth.getYear(), individualDateOfBirth.getMonthValue(), individualDateOfBirth.getDayOfMonth(), individualPlaceOfBirth, individualNationality, individualGender, individualEyeColour, individualPhoneNumber, individualPostalAddress, individualHomeAddress, password);

      //Passing the temporary Next of Kin details into the Individual object
      counter = 0;
      while (counter < temporaryNextOfKin.size()) {
         NextOfKin nextOfKin = temporaryNextOfKin.get(counter);
         newIndividual.addNextOfKin(nextOfKin.getIdNumber(), nextOfKin.getForenames(), nextOfKin.getLastname(), nextOfKin.getDateOfBirth(), nextOfKin.getGender(), nextOfKin.getPhoneNumber(), nextOfKin.getPostalAddress(), nextOfKin.getHomeAddress(), nextOfKin.getRelationship());
         counter++;
      }

      //Passing the temporary additional income sources into the Individual object as well
      counter = 0;
      while (counter < temporaryAdditionalIncomeSources.size()) {
         newIndividual.addAdditionalIncomeSources(
            temporaryAdditionalIncomeSources.get(counter).getSourceOfIncome()
         );
         counter++;
      }

      //Passing Employment to the Individual object using its setter
      newIndividual.setEmployment(temporaryEmployment);

      //Adding the completed Individual to CustomerStorage
      customerStorage.getIndividuals().add(newIndividual);

      showMessage("Individual registration completed successfully!");
      clearRegistrationForm();
      navigateToLogin(event);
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
   

   private boolean hasUnconfirmedNextOfKinDetails() {
      return !IndividualNextOfKinIDTextField.getText().trim().isEmpty() || !IndividualNextOfKinForenamesTextField.getText().trim().isEmpty() || !IndividualNextOfKinLastnameTextField.getText().trim().isEmpty() || IndividualNextOfKinDateOfBirthField.getValue() != null || IndividualNextOfKinMaleRadio.isSelected() || IndividualNextOfKinFemaleRadio.isSelected() || !IndividualNextOfKinPhoneNumberTextField.getText().trim().isEmpty() || !IndividualNextOfKinPostalAddressTextField.getText().trim().isEmpty() || !IndividualNextOfKinHomeAddressTextField.getText().trim().isEmpty() || !IndividualNextOfKinRelationshipTextField.getText().trim().isEmpty();
   }

   private void clearNextOfKinFields() {
      IndividualNextOfKinIDTextField.clear();
      IndividualNextOfKinForenamesTextField.clear();
      IndividualNextOfKinLastnameTextField.clear();
      IndividualNextOfKinDateOfBirthField.setValue(null);
      IndividualNextOfKinMaleRadio.getToggleGroup().selectToggle(null);
      IndividualNextOfKinPhoneNumberTextField.clear();
      IndividualNextOfKinPostalAddressTextField.clear();
      IndividualNextOfKinHomeAddressTextField.clear();
      IndividualNextOfKinRelationshipTextField.clear();
   }

   private void clearRegistrationForm() {
      IndividualIDTextField.clear();
      IndividualForenamesTextField.clear();
      IndividualLastnameTextField.clear();
      IndividualDateOfBirthField.setValue(null);
      IndividualPlaceOfBirthTextField.clear();
      IndividualNationalityTextField.clear();
      IndividualMaleRadio.getToggleGroup().selectToggle(null);
      IndividualEyeColourTextField.clear();
      IndividualPhoneNumberTextField.clear();
      IndividualPostalAddressTextField.clear();
      IndividualHomeAddressTextField.clear();

      clearNextOfKinFields();

      IndividualEmpCompanyNameTextField.clear();
      IndividualEmpCompanyAddressTextField.clear();
      IndividualEmpAnnualSalaryTextField.clear();
      IndividualEmpPositionTextField.clear();
      IndividualEmpDateField.setValue(null);
      IndividualIncomeSourcesTextField.clear();

      IndividualPasswordTextField.clear();
      IndividualPasswordConfirmationTextField.clear();

      individualID = "";
      individualForenames = "";
      individualLastname = "";
      individualDateOfBirth = null;
      individualPlaceOfBirth = "";
      individualNationality = "";
      individualGender = ' ';
      individualEyeColour = "";
      individualPhoneNumber = "";
      individualPostalAddress = "";
      individualHomeAddress = "";

      temporaryNextOfKin.clear();
      temporaryEmployment = null;
      temporaryAdditionalIncomeSources.clear();

      IndividualNextOfKinTab.setVisible(false);
      IndividualEmpTab.setVisible(false);
      IndividualPasswordTab.setVisible(false);
      IndividualIdentityDetailsTab.setVisible(true);
   }
}
