package org.example.model;

public class HealthInsurancePolicy extends policy{
    public HealthInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId,premiumAmount,termYears);
    }

    public double CalcuateMaturityAmount(){
        return (premiumAmount*termYears*1.1);
    }
}
