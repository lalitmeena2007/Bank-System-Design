package com.wipro.bank.service;

import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.*;

public class BankService {

    public boolean ValidateData(float principal, int tenure, int age, String gender) {

        try {
            if (principal >= 500 &&
                (tenure == 5 || tenure == 10) &&
                (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")) &&
                age <= 100) {

                return true;
            } else {
                throw new BankValidationException();
            }

        } catch (BankValidationException e) {
            System.out.println(e);
            return false;
        }
    }

    public void calculate(float principal,int tenure,int age,String gender) {

        boolean isValid = ValidateData(principal,tenure,age,gender);

        if (isValid) {
            RDAccount r = new RDAccount(tenure,principal);
            r.setInterest(age, gender);
             float mat=(r.calculateAmountDepoited());
             float tp=(r.calculateInterest());
            System.out.println(r.CalculateMaturityAmount(tp,mat));
             
        }
    }
}
