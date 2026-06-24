package in.kce.main;

import java.util.Scanner;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Employee Management");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch one Employee");
        System.out.println("4. Fetch All Employee");
        System.out.println("5. Delete Employee");

        int option = sc.nextInt();

        switch (option) {

        case 1:

            System.out.println("Enter Employee Id:");
            int empId = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String empName = sc.nextLine();

            System.out.println("Enter Designation:");
            String designation = sc.nextLine();

            EmployeeService employeeService = new EmployeeService();

            boolean result = employeeService.saveEmployee(empId, empName, designation);

            if (result) {
                System.out.println("Employee Stored Successfully");
            } else {
                System.out.println("Failed to Store Employee");
            }

            break;

        default:
            System.out.println("Invalid Option");
        }

        sc.close();
    }
}