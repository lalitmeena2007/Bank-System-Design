package com.wipro.bank.acc;

public abstract class Account {
	int tenure;
	float principal;
	float rateOfInterest;
	public void setInterest(int age,String gender) {
		if(age<60 && gender.equalsIgnoreCase("Male")){
			 rateOfInterest=9.8f;
		}
		else if(age>=60 && gender.equalsIgnoreCase("Male")){
			 rateOfInterest=10.5f;
		}
		else if(age<58 && gender.equalsIgnoreCase("Female")){
			 rateOfInterest=10.2f;
		}
		else {
			 rateOfInterest=10.8f;
		}
	}
	public float CalculateMaturityAmount(float totalPrincipleeposited,float maturityInterest) {
		float total_sum= totalPrincipleeposited + maturityInterest;
		return total_sum;
	}
	public abstract float calculateInterest();
	public abstract float calculateAmountDepoited();
	
}