package org.example.factory;

import org.example.model.HealthInsurancePolicy;
import org.example.model.LifeInsurancePolicy;
import org.example.model.TermInsurancePolicy;
import org.example.model.policy;

public class PolicyFactory {
    public static policy createPolicy(String type, String policyId, double premium, int termYears){
        switch(type.toLowerCase()){
            case "life":
                return new LifeInsurancePolicy(policyId, premium, termYears);
            case "health":
                return new HealthInsurancePolicy(policyId, premium, termYears);
            case "term":
                return new TermInsurancePolicy(policyId, premium, termYears);
            default:
                throw new IllegalArgumentException("Unknown policy type: " + type);
        }
    }
}
