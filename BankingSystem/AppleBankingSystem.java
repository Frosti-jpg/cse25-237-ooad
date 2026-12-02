package BankingSystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppleBankingSystem extends Application {

   private final CustomerStorage customerStorage = new CustomerStorage();

   @Override
   public void start(Stage primaryStage) throws Exception {

      FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginView.fxml"));
      Parent root = loader.load();

      LoginController controller = loader.getController(); //gets access to that logincontroller the FXMLLoader made then gives it access to the app window.
      controller.setPrimaryStage(primaryStage);
      controller.setCustomerStorage(customerStorage);

      Scene myScene = new Scene(root, 556, 796);

      primaryStage.setScene(myScene);
      primaryStage.setTitle("Apple™ Bank System");
      primaryStage.show();
   }

   public static void main(String[] args) {
      launch(args);
   }
}