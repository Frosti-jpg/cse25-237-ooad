package BankingSystem;

import java.util.ArrayList;

public class CustomerStorage {
   private Customer currentCustomer;
   private ArrayList<Individual> individuals;
   private ArrayList<Company> companies;
   
   //no arg constructor
   public CustomerStorage() {
      individuals = new ArrayList<>();
      companies = new ArrayList<>();
   }
   
   //setter
   public void setIndividuals(ArrayList<Individual> individuals) {
      this.individuals = individuals;
   }
   
   public void setCompanies(ArrayList<Company> companies) {
      this.companies = companies;
   }
   
   public void setCurrentCustomer(Customer currentCustomer) {
      this.currentCustomer = currentCustomer;
   }
   
   //getter
   public ArrayList<Individual> getIndividuals() {
      return individuals;
   }
   
   public ArrayList<Company> getCompanies() {
      return companies;
   }
   
   public Customer getCurrentCustomer() {
      return currentCustomer;
   }
}