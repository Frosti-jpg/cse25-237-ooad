package BankingSystem;

import java.util.ArrayList;

public abstract class Customer {

   private SavingsAcc savingsAcc;
   private InvestmentAcc investmentAcc;
   private ArrayList<TransactionHistory> transactionHistory;

   private String password;
   
   public Customer() {
      savingsAcc = null;
      investmentAcc = null;
      transactionHistory = new ArrayList<>();

      password = "";
   }

   public Customer(String password) {
      this.password = password;
      savingsAcc = null;
      investmentAcc = null;
      transactionHistory = new ArrayList<>();
   }

   public Customer(SavingsAcc savingsAcc, InvestmentAcc investmentAcc, String password) {
      this.savingsAcc = savingsAcc;
      this.investmentAcc = investmentAcc;
      transactionHistory = new ArrayList<>();

      this.password = password;
   }


   //setters

   public void setSavingsAcc(SavingsAcc savingsAcc) {
      this.savingsAcc = savingsAcc;
   }

   public void setInvestmentAcc(InvestmentAcc investmentAcc) {
      this.investmentAcc = investmentAcc;
   }

   public void setPassword(String password) {
      this.password = password;
   }


   //getters

   public SavingsAcc getSavingsAcc() {     //remember, when I get the class, I have to method chain, I invoke this get method, then the get method from the next class
      return savingsAcc;
   }

   public InvestmentAcc getInvestmentAcc() {
      return investmentAcc;
   }

   public String getPassword() {
      return password;
   }

   public ArrayList<TransactionHistory> getTransactionHistory() {
       return transactionHistory;
   }


   public abstract String getCustomerDetails();



   //open Accounts

   public void openSavingsAcc(String accountNo, String branch) {
      if (this.savingsAcc == null) {
         this.savingsAcc = new SavingsAcc(accountNo, branch, this);
         return;
      } else {
         System.out.println("Error: Account already exists.");
         return;
      }
   }

   public void openInvestmentAcc(String accountNo, String branch, double amount) {
      if (amount < 500.00) {
         System.out.println("Error: You must deposit atleast BWP500 to activate this Account.");
         return;
      } else if (investmentAcc == null) {
         this.investmentAcc = new InvestmentAcc(accountNo, branch, this);
         this.investmentAcc.deposit(amount);
         return;
      } else {
         System.out.println("Error: Account already exists.");
         return;
      }
      
   }
}