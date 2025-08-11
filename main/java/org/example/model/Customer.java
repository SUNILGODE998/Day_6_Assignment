package org.example.model;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Customer {

    private final String customerId;
    private String name;
    private int age;
    private Map<String, policy> policies;

    public Customer(String customerId, String name, int age) {
        this.customerId = customerId;
        this.name = name;
        this.age = age;
        this.policies = new HashMap<>();
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public Map<String, policy> getPolicies() { return policies; }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(customerId, customer.customerId);
    }

    public int hashCode() {
        return Objects.hash(customerId);
    }

}
