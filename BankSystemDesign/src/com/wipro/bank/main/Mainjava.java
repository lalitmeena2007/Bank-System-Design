package com.wipro.bank.main;
import java.util.*;

import com.wipro.bank.service.BankService;

public class Mainjava {
public static void main(String[] args) {
	Scanner in = new Scanner(System.in);
	System.out.println("Enter the Tenure(5 or 10) ");
	 {
		int tenure=in.nextInt();
		
		System.out.println("Enter principal amt >=500:");
		int principal=in.nextInt();
		
		System.out.println("Enter user age");
		int age=in.nextInt();
		
		System.out.println("Enter user's gender");
		String gender=in.next();
		
		BankService service=new BankService();
		service.calculate(principal, tenure, age, gender);
	}
}
}