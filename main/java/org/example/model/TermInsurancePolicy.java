package org.example.model;

public class TermInsurancePolicy extends  policy{

    public TermInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    public double calculateMaturityAmount() {
        return 0;
    }
}
