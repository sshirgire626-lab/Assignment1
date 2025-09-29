package Assighment1;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

public class account {
	
			    int accno;
			    String accname;
			    double balance;

			    // Constructor
			    public account(int accno, String accname, double balance) {
			        this.accno = accno;
			        this.accname = accname;
			        this.balance = balance;
			    }

			    // Display method
			    public void display() {
			        System.out.println("Acc No: " + accno + ", Name: " + accname + ", Balance: ₹" + balance);
			    }

			    // Static method to sort accounts by balance
			    public static void sortAccount(account[] accounts) {
			        Arrays.sort(accounts, Comparator.comparingDouble(a -> a.balance));
			    }
			

			//public class AccountManager {
			    public static void main(String[] args) {
			        Scanner sc = new Scanner(System.in);

			        System.out.print("Enter number of accounts: ");
			        int n = sc.nextInt();
			        sc.nextLine(); // Consume newline

			        account[] accounts = new account[n];

			        // Input account details
			        for (int i = 0; i < n; i++) {
			            System.out.println("\nEnter details for Account " + (i + 1) + ":");
			            System.out.print("Account Number: ");
			            int accno = sc.nextInt();
			            sc.nextLine(); // Consume newline
			            System.out.print("Account Name: ");
			            String accname = sc.nextLine();
			            System.out.print("Balance: ");
			            double balance = sc.nextDouble();

			            accounts[i] = new account(accno, accname, balance);
			        }

			        // Sort accounts by balance
			        account.sortAccount(accounts);

			        // Display sorted accounts
			        System.out.println("\nAccounts sorted by balance:");
			        for (account acc : accounts) {
			            acc.display();
			        }

			        sc.close();
			    }

}
