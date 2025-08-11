package org.example.model;

import java.util.Objects;

public class policy {

    private final String policyId;
    public double premiumAmount;
    protected int termYears;

    public policy(String policyId, double premiumAmount, int termYears) {
        this.policyId = policyId;
        this.premiumAmount = premiumAmount;
        this.termYears = termYears;
    }

    public final String getPolicyId(){
        return policyId;
    }

    public double calculateMaturityAmount() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        policy policy = (policy) o;
        return Objects.equals(policyId, policy.policyId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(policyId);
    }
}
