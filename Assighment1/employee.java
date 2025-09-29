package Assighment1;
import java.util.Scanner;
public class employee {
		//set B
	//2.Write a java program which define class Employee with data member as name and salary.
		//Program store the information of 5 Employees. (Use array of object)

	    static class Emp {
	        String name;
	        double salary;

	        Emp(String name, double salary) {
	            this.name = name;
	            this.salary = salary;
	        }

	        void display() {
	            System.out.println("Name: " + name + ", Salary: ₹" + salary);
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        Emp[] employees = new Emp[5];

	        for (int i = 0; i < employees.length; i++) {
	            System.out.println("Enter details for Employee " + (i + 1) + ":");
	            System.out.print("Name: ");
	            String name = sc.nextLine();
	            System.out.print("Salary: ₹");
	            double salary = sc.nextDouble();
	            sc.nextLine(); // Consume newline

	            employees[i] = new Emp(name, salary);
	        }

	        System.out.println("\n--- Employee Details ---");
	        for (Emp emp : employees) {
	            emp.display();
	        }

	        sc.close();
	    }

}
