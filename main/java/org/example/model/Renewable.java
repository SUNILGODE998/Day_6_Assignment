package org.example.model;

public class Renewable {

    void renew(){
        System.out.println("Policy is renewed for standard term.");
    }

    static boolean isRenewable(policy policy){
        return policy.getClass() == TermInsurancePolicy.class;
    }
}
