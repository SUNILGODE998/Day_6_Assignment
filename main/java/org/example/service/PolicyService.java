// PolicyService.java
package org.example.service;

import org.example.exceptions.customerNotFoundException;
import org.example.exceptions.policyNotFoundException;
import org.example.factory.PolicyFactory;
import org.example.model.Customer;
import org.example.model.policy;
import org.example.repository.Repository;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.Comparator;

public class PolicyService {
    // Singleton instance
    private static volatile PolicyService instance;
    private final Repository<Customer> customerRepository;

    // Private constructor for Singleton pattern
    private PolicyService() {
        this.customerRepository = new Repository<>();
    }

    // Thread-safe Singleton getInstance method
    public static PolicyService getInstance() {
        if (instance == null) {
            synchronized (PolicyService.class) {
                if (instance == null) {
                    instance = new PolicyService();
                }
            }
        }
        return instance;
    }

    // Operations to implement

    public void addCustomer(Customer customer) {
        customerRepository.add(customer.getCustomerId(), customer);
        System.out.println("Customer " + customer.getName() + " added successfully.");
    }

    public void addPolicy(String customerId, String policyType, String policyId, double premium, int termYears) {
        Customer customer = customerRepository.getById(customerId);
        if (customer == null) {
            throw new customerNotFoundException("Customer with ID " + customerId + " not found.");
        }

        policy newPolicy = PolicyFactory.createPolicy(policyType, policyId, premium, termYears);
        customer.getPolicies().put(policyId, newPolicy);
        System.out.println("Policy " + policyId + " added for customer " + customer.getName());
    }

    public void listAllCustomers() {
        System.out.println("--- All Customers ---");
        customerRepository.listAll().forEach(customer -> {
            System.out.println("ID: " + customer.getCustomerId() + ", Name: " + customer.getName());
            if (!customer.getPolicies().isEmpty()) {
                System.out.println("  Policies:");
                customer.getPolicies().forEach((id, policy) ->
                        System.out.println("    - " + id + " (" + policy.getClass().getSimpleName() + ")")
                );
            }
        });
    }

    public double calculateTotalMaturityAmount(String customerId) {
        Customer customer = customerRepository.getById(customerId);
        if (customer == null) {
            throw new customerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        return customer.getPolicies().values().stream()
                .mapToDouble(policy::calculateMaturityAmount)
                .sum();
    }

    public void removePolicy(String customerId, String policyId) {
        Customer customer = customerRepository.getById(customerId);
        if (customer == null) {
            throw new customerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        if (customer.getPolicies().remove(policyId) == null) {
            throw new policyNotFoundException("Policy with ID " + policyId + " not found for this customer.");
        }
        System.out.println("Policy " + policyId + " removed from customer " + customerId);
    }

    public void removeCustomer(String customerId) {
        customerRepository.remove(customerId);
        System.out.println("Customer with ID " + customerId + " removed.");
    }

    public void displayAllCustomersSortedByName() {
        System.out.println("--- All Customers Sorted by Name ---");
        // Using TreeMap for natural sorting by key, which we'll use as the customer name.
        TreeMap<String, Customer> sortedCustomers = new TreeMap<>();
        customerRepository.listAll().forEach(c -> sortedCustomers.put(c.getName(), c));

        sortedCustomers.forEach((name, customer) ->
                System.out.println("Name: " + name + ", ID: " + customer.getCustomerId()));
    }

    public void displayAllPoliciesSortedByPremium() {
        System.out.println("--- All Policies Sorted by Premium Amount ---");

        // A Comparator to sort policies by premium amount
        Comparator<policy> byPremium = Comparator.comparingDouble(p -> p.premiumAmount);

        customerRepository.listAll().stream()
                .flatMap(c -> c.getPolicies().values().stream())
                .sorted(byPremium)
                .forEach(p -> System.out.println("Policy ID: " + p.getPolicyId() + ", Premium: " + p.premiumAmount));
    }

    public Map<String, List<String>> exportCustomerData() {
        return customerRepository.listAll().stream()
                .collect(Collectors.toMap(
                        Customer::getName,
                        c -> c.getPolicies().keySet().stream().collect(Collectors.toList())
                ));
    }

}