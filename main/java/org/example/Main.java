// Main.java
package org.example;

import org.example.exceptions.customerNotFoundException;
import org.example.model.Customer;
import org.example.service.PolicyService;

public class Main {
    public static void main(String[] args) {
        // Get the singleton instance of PolicyService
        PolicyService policyService = PolicyService.getInstance();

        // 1. Add customers
        Customer cust1 = new Customer("CUST001", "Sunil Gode", 21);
        Customer cust2 = new Customer("CUST002", "Shivam Singh", 22);
        policyService.addCustomer(cust1);
        policyService.addCustomer(cust2);

        // 2. Add policies for customers
        try {
            policyService.addPolicy("CUST001", "life", "LIF70", 10000, 15);
            policyService.addPolicy("CUST001", "health", "HEA001", 5000, 10);
            policyService.addPolicy("CUST002", "term", "TRM001", 2000, 20);
        } catch (customerNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }

        // 3. List all customers and their policies
        System.out.println();
        policyService.listAllCustomers();

        // 4. Calculate total maturity amount for a customer
        System.out.println();
        try {
            double maturityAmount = policyService.calculateTotalMaturityAmount("CUST001");
            System.out.printf("Total maturity amount for CUST001: %.2f%n", maturityAmount);
        } catch (customerNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }

        // 5. Display customers sorted by name
        System.out.println();
        policyService.displayAllCustomersSortedByName();

        // 6. Display policies sorted by premium
        System.out.println();
        policyService.displayAllPoliciesSortedByPremium();

        // 7. Remove a policy and a customer
        System.out.println();
        policyService.removePolicy("CUST001", "HEA001");
        policyService.removeCustomer("CUST002");

        // 8. Final check after removal
        System.out.println("\n--- Final Customer List ---");
        policyService.listAllCustomers();
    }
}