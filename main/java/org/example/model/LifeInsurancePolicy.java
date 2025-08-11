package org.example.model;

public class LifeInsurancePolicy extends policy{
    public LifeInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    public double CalcuateMaturityAmount(){
        return (premiumAmount*termYears*1.5)+50000;
    }
}
