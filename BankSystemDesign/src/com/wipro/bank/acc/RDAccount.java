package com.wipro.bank.acc;

public class RDAccount extends Account {

    public  RDAccount(int tenure, float principal) {
        this.tenure = tenure;
        this.principal = principal;
    }

    
    public float calculateInterest() {
        float amountDeposited = calculateAmountDepoited();

        return (float)(amountDeposited *
                Math.pow(1+(rateOfInterest/100.0)/ 4, 4 * tenure)
                - amountDeposited);
    }

	@Override
	public float calculateAmountDepoited() {
		return principal*12*tenure;
		 
	}
}